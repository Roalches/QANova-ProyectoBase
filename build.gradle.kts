plugins {
    java
}

group = "com.automation"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    // Selenium
    implementation("org.seleniumhq.selenium:selenium-java:4.16.1")

    // Cucumber
    implementation("io.cucumber:cucumber-java:7.14.0")
    implementation("io.cucumber:cucumber-junit:7.14.0")

    // JUnit
    implementation("junit:junit:4.13.2")

    // WebDriverManager
    implementation("io.github.bonigarcia:webdrivermanager:5.6.3")
}

tasks.test {
    systemProperty(
        "cucumber.options",
        System.getProperty("cucumber.options") ?: ""
    )
}
