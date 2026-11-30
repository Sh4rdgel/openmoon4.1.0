version = "1.0.33"
base.archivesName.set("client-scripting-api")
dependencies {
    implementation(project(":libs:scripting-annotations"))
    implementation("org.luaj:luaj-jse:3.0.1")
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
}
tasks.withType<JavaCompile>().configureEach {
    options.isDebug = true
    options.debugOptions.debugLevel = "source,lines,vars"
}
