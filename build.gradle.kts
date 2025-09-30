plugins {
    id("java")
}

group = "br.com.hidrometro"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.20")
    // https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind
    implementation("com.fasterxml.jackson.core:jackson-databind:2.20.0")
    // https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-core
    implementation("com.fasterxml.jackson.core:jackson-core:2.20.0")
}

tasks.test {
    useJUnitPlatform()
}

// Ensure Java compilation uses UTF-8 encoding so source files with accents compile on Windows
tasks.withType(org.gradle.api.tasks.compile.JavaCompile::class.java).configureEach {
    options.encoding = "UTF-8"
}

// Configure Javadoc generation to use UTF-8 as well (prevents unmappable char errors)
tasks.withType(org.gradle.api.tasks.javadoc.Javadoc::class.java).configureEach {
    (options as org.gradle.external.javadoc.StandardJavadocDocletOptions).encoding = "UTF-8"
}

// For the Gradle daemon / forked JVMs, prefer UTF-8 too
java {
    withJavadocJar()
}

tasks.withType(org.gradle.api.tasks.testing.Test::class.java).configureEach {
    jvmArgs = listOf("-Dfile.encoding=UTF-8")
}