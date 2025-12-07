plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.serialization)
}

group = "me.nathanfallet.ktornativeworkertutorial"
version = "1.0"

repositories {
    mavenCentral()
}

kotlin {
    // Add more targets as needed
    jvm {
        mainRun {
            mainClass.set("me.nathanfallet.ktornativeworkertutorial.ApplicationKt")
        }
    }
    listOf(
        linuxX64(),
        macosArm64(),
        mingwX64()
    ).forEach {
        it.binaries {
            executable {
                entryPoint = "me.nathanfallet.ktornativeworkertutorial.main"
            }
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.ktor.server.core)
            implementation(libs.ktor.server.cio)
            implementation(libs.ktor.server.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.koin.core)
            implementation(libs.koin.ktor)
            implementation(libs.amqp)
            implementation(libs.flareon.messaging)
        }
        jvmMain.dependencies {
            // Required for logging to appear on JVM
            implementation(libs.logback.core)
            implementation(libs.logback.classic)
        }
    }
}
