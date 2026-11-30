import java.util.zip.ZipFile

allprojects {
    group = "com.moon"
    version = "4.1.0"

    repositories {
        mavenCentral()
        maven("https://libraries.minecraft.net")
        maven("https://repo.hypixel.net/repository/Hypixel")
        maven("https://repo.viaversion.com")
        maven("https://jitpack.io")
    }
}

subprojects {
    if (childProjects.isNotEmpty()) return@subprojects

    apply(plugin = "java")

    extensions.configure<JavaPluginExtension> {
        val isMoonLib = path.startsWith(":libs:")
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(if (isMoonLib) 17 else 27))
            vendor.set(JvmVendorSpec.ADOPTIUM)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }

    if (!path.startsWith(":vendor")) {
        tasks.register("verifySubprojectClasspathIsolation") {
            group = "verification"
            val compileCp = configurations.named("compileClasspath")
            val runtimeCp = configurations.named("runtimeClasspath")
            inputs.files(compileCp)
            inputs.files(runtimeCp)
            doLast {
                val violations = mutableListOf<String>()
                for ((cfgName, cfg) in listOf("compileClasspath" to compileCp.get(), "runtimeClasspath" to runtimeCp.get())) {
                    for (dep in cfg.allDependencies) {
                        if (dep is ProjectDependency && dep.path.startsWith(":vendor")) {
                            violations.add("${project.path}:$cfgName depends on vendor project ${dep.path}")
                        }
                    }
                    for (f in cfg.files) {
                        val norm = f.absolutePath.replace('\\', '/')
                        if (norm.contains("/vendor/") || f.name.contains("moon-api") || f.name.contains("api_native")) {
                            violations.add("${project.path}:$cfgName resolves vendor artifact $norm")
                        }
                    }
                }
                if (violations.isNotEmpty()) {
                    throw GradleException("Classpath isolation check failed:\n" + violations.joinToString("\n"))
                }
            }
        }
    }
}

tasks.register("verifyVendorIsolation") {
    group = "verification"
    description = "Verifies that :vendor is isolated from :client and :libs:* and no native binaries are bundled."
    dependsOn(
        ":client:jar",
        ":client:test",
        ":client:verifySubprojectClasspathIsolation",
        ":libs:commons:jar",
        ":libs:commons:verifySubprojectClasspathIsolation",
        ":libs:events:jar",
        ":libs:events:verifySubprojectClasspathIsolation",
        ":libs:scripting-api:jar",
        ":libs:scripting-api:verifySubprojectClasspathIsolation",
        ":libs:scripting-annotations:jar",
        ":libs:scripting-annotations:verifySubprojectClasspathIsolation"
    )

    doLast {
        val violations = mutableListOf<String>()
        val forbiddenTokens = listOf("com.moon.security", "com/moon/security", "moon-api", "api_native", "backend.moonclient.xyz")
        val nativeLoadPatterns = listOf(
            Regex("""\bSystem\.load(Library)?\s*\("""),
            Regex("""\bRuntime\.getRuntime\(\)\.load(Library)?\s*\("""),
            Regex("""\bNative\.load\s*\("""),
            Regex("""\bNativeLibrary\.getInstance\s*\(""")
        )

        val scanRoots = listOf(
            file("client/src/main"),
            file("libs/commons/src/main"),
            file("libs/events/src/main"),
            file("libs/scripting-api/src/main"),
            file("libs/scripting-annotations/src/main")
        )
        for (root in scanRoots) {
            if (!root.exists()) continue
            root.walkTopDown().filter { it.isFile }.forEach { f ->
                val rel = f.relativeTo(projectDir).path.replace('\\', '/')
                val isSource = f.extension == "java" || f.extension == "kt"
                val isTextRes = f.extension in setOf("xml", "json", "properties", "txt", "cfg", "vsh", "fsh", "glsl", "lang", "mf", "MF") || rel.contains("META-INF/services/")
                if (isSource || isTextRes) {
                    val txt = f.readText(Charsets.UTF_8)
                    for (tok in forbiddenTokens) {
                        if (txt.contains(tok)) {
                            violations.add("$rel contains forbidden vendor reference '$tok'")
                        }
                    }
                    if (isSource) {
                        if (txt.contains("\"natives/") || txt.contains("/natives/")) {
                            violations.add("$rel references resource path prefix 'natives/'")
                        }
                        for (rx in nativeLoadPatterns) {
                            if (rx.containsMatchIn(txt)) {
                                violations.add("$rel contains native-loading call matching ${rx.pattern}")
                            }
                        }
                    }
                }
            }
        }

        val forbiddenExts = setOf("so", "dll", "dylib", "i64", "idb", "jnilib")
        projectDir.walkTopDown()
            .onEnter { dir ->
                val rel = dir.relativeTo(projectDir).path.replace('\\', '/')
                !(dir.name == ".git" || dir.name == ".gradle" || dir.name == "build" || rel == "vendor/native/target")
            }
            .filter { it.isFile }
            .forEach { f ->
                if (f.extension.lowercase() in forbiddenExts) {
                    val rel = f.relativeTo(projectDir).path.replace('\\', '/')
                    violations.add("Forbidden native/binary file in repository: $rel")
                }
            }

        val clientJar = file("client/build/libs/client-${project.version}.jar")
        if (!clientJar.exists()) {
            violations.add("Built client jar missing at ${clientJar.absolutePath}")
        } else {
            ZipFile(clientJar).use { zf ->
                val entries = zf.entries()
                while (entries.hasMoreElements()) {
                    val e = entries.nextElement()
                    if (e.name.startsWith("natives/") || e.name.contains("/natives/")) {
                        violations.add("Client jar contains forbidden natives/ entry: ${e.name}")
                    }
                    if (e.name.startsWith("com/moon/security/")) {
                        violations.add("Client jar contains vendor class: ${e.name}")
                    }
                }
            }
        }

        if (violations.isNotEmpty()) {
            throw GradleException("verifyVendorIsolation failed (${violations.size} violations):\n" + violations.joinToString("\n"))
        }
        println("verifyVendorIsolation passed: 0 violations.")
    }
}
