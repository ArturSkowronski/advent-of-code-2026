plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}

// Run one day from the command line: ./gradlew run -Pday=01
tasks.register<JavaExec>("run") {
    group = "application"
    description = "Runs the solution for the day given with -Pday=NN"
    val day = providers.gradleProperty("day").orElse("01").map { it.padStart(2, '0') }
    mainClass.set(day.map { "Day${it}Kt" })
    classpath = sourceSets["main"].runtimeClasspath
}
