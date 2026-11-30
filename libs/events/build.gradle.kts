version = "0.2.1"
base.archivesName.set("client-events")
dependencies {
    implementation(project(":libs:commons"))
    compileOnly("org.jetbrains:annotations:26.1.0")
}
tasks.withType<JavaCompile>().configureEach {
    options.isDebug = true
    options.debugOptions.debugLevel = "source,lines,vars"
}
