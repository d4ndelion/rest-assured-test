plugins {
    id("java")
    kotlin("jvm")
}

group = "com.dandelion.restassuredtest"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit)
    testRuntimeOnly(libs.junit.platform)
    testImplementation(libs.slf4j.bom)
    testImplementation(libs.slf4j)
    testImplementation(libs.rest.assured)
    testImplementation(libs.rest.assured.json.validator)
    testRuntimeOnly(libs.rest.assured.json.path)
    testImplementation(libs.jackson.databind)
}

tasks.test {
    useJUnitPlatform()
}
