plugins {
    kotlin("jvm") version "2.2.21"
}

group = "de.gbrown"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

// ./gradlew solve -Pday=3  ->  runs main() of Day03.kt against inputs/Day03.txt
val solve by tasks.registering(JavaExec::class) {
    group = "advent of code"
    description = "Solves a day against its real input. Usage: ./gradlew solve -Pday=3"
    val day = providers.gradleProperty("day").map { it.padStart(2, '0') }
    mainClass.set(day.map { "de.gbrown.aoc.Day${it}Kt" })
    classpath = sourceSets.main.get().runtimeClasspath
    workingDir = rootDir
}
