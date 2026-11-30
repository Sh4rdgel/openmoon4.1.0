version = "1.1.0"
base.archivesName.set("client-scripting-annotations")
tasks.withType<JavaCompile>().configureEach {
    options.isDebug = true
    options.debugOptions.debugLevel = "source,lines,vars"
}
