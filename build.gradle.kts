plugins {
    id("java")
}

group = "ru.netology"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation("io.appium:java-client:9.2.3")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.20.0")
}

tasks.test {
    useJUnit()
}