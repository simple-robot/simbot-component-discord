/*
 * Copyright (c) 2023-2024. ForteScarlet.
 *
 * This file is part of simbot-component-qq-guild.
 *
 * simbot-component-qq-guild is free software: you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation,
 * either version 3 of the License, or (at your option) any later version.
 *
 * simbot-component-qq-guild is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License along with simbot-component-qq-guild.
 * If not, see <https://www.gnu.org/licenses/>.
 */

// import love.forte.gradle.common.core.project.setup
// import love.forte.gradle.common.kotlin.multiplatform.applyTier3
import love.forte.simbot.gradle.applyTier1
import love.forte.simbot.gradle.applyTier2
import love.forte.simbot.gradle.applyTier3

plugins {
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("simbot-discord-dokka-partial-configure")
    // alias(libs.plugins.ksp)
}

setup(P.ComponentDiscord)

configJavaCompileWithModule("simbot.component.discord.common")
apply(plugin = "simbot-discord-multiplatform-maven-publish")

//configJsTestTasks()

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcompanion-blocks")
    }

    explicitApi()
    applyDefaultHierarchyTemplate()

    configKotlinJvm()

    js {
        configJs()
    }
    wasmJs {
        nodejs()
        binaries.library()
    }

    // Kotlin 2.5.0 no longer supports the deprecated Intel macOS and x86_64 Apple targets.
    // applyTier1(macosX64 = false)
    applyTier1()
    // Kotlin 2.5.0 no longer supports these deprecated Apple targets.
    // applyTier2(watchosX64 = false, watchosArm32 = false, tvosX64 = false)
    applyTier2()
    applyTier3()

    sourceSets {
        commonMain.dependencies {
            // model(libs.kotlinx.coroutines.core)

            // model(libs.simbot.logger)
            // model(libs.simbot.common.apidefinition)
            // model(libs.simbot.common.suspend)
            // model(libs.simbot.common.core)
            // model(libs.simbot.common.annotations)
            //
            // model(libs.ktor.client.core)
            // model(libs.ktor.client.contentNegotiation)
            api(libs.kotlinx.serialization.json)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.kotlinx.serialization.json)
            // implementation(libs.kotlinx.coroutines.test)
            // https://ktor.io/docs/http-client-testing.html
            // implementation(libs.ktor.client.mock)
        }

        jvmTest.dependencies {
            // implementation(libs.ktor.client.cio)
            // implementation(libs.log4j.model)
            // implementation(libs.log4j.core)
            // implementation(libs.log4j.slf4j2)
            // implementation(libs.kotlinx.coroutines.reactor)
            // implementation(libs.reactor.core)
            // implementation(libs.kotlinx.coroutines.debug)
        }

        jsMain.dependencies {
            // model(libs.ktor.client.js)
        }

        mingwTest.dependencies {
            // implementation(libs.ktor.client.winhttp)
        }
    }

}
