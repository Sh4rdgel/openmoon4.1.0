version = "0.1.1"
base.archivesName.set("client-commons")
tasks.withType<JavaCompile>().configureEach {
    options.isDebug = true
    options.debugOptions.debugLevel = "source,lines,vars"
}
