plugins {
    id("application")
    id("org.openjfx.javafxplugin") version "0.1.0"
}

java {
    toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
}

repositories { mavenCentral() }

dependencies {
    // UI
    implementation("org.openjfx:javafx-controls:21.0.5")
    implementation("org.openjfx:javafx-fxml:21.0.5")
    implementation("org.controlsfx:controlsfx:11.2.1")
    implementation("io.github.mkpaz:atlantafx-base:2.1.0")

    // DI
    implementation("com.google.inject:guice:7.0.0") {
        exclude(group = "com.google.guava", module = "guava")
    }
    implementation("com.google.guava:guava:33.4.8-jre")

    // БД и миграции
    implementation("org.xerial:sqlite-jdbc:3.46.0.0")
    implementation("org.flywaydb:flyway-core:10.16.0")

    // jOOQ
    implementation("org.jooq:jooq:3.19.11")

    // Планирование
    implementation("org.quartz-scheduler:quartz:2.3.2")

    // Конфиг
    implementation("org.aeonbits.owner:owner:1.0.12")

    // Логи
    implementation("org.slf4j:slf4j-api:2.0.13")
    runtimeOnly("ch.qos.logback:logback-classic:1.5.6")

    // Маппинг
    implementation("org.mapstruct:mapstruct:1.5.5.Final")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.5.5.Final")

    // Тестирование
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testImplementation("org.assertj:assertj-core:3.25.3")
    testImplementation("org.testfx:testfx-junit5:4.0.18")
}

application {
    mainClass.set("ru.elfracturado.Main")
}

tasks.test { useJUnitPlatform() }

javafx {
    version = "21.0.5"
    modules = listOf("javafx.controls", "javafx.fxml")
}
