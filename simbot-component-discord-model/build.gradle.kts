/*
 * Copyright (c) 2026. ForteScarlet.
 *
 * This file is part of simbot-component-discord.
 *
 * simbot-component-discord is free software: you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation,
 * either version 3 of the License, or (at your option) any later version.
 *
 * simbot-component-discord is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License along with simbot-component-discord.
 * If not, see <https://www.gnu.org/licenses/>.
 */

// import love.forte.gradle.common.core.project.setup
// import love.forte.gradle.common.kotlin.multiplatform.applyTier3
import love.forte.simbot.gradle.applyTier1
import love.forte.simbot.gradle.applyTier2
import love.forte.simbot.gradle.applyTier3
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    kotlin("multiplatform")
    kotlin("plugin.serialization")
    id("simbot-discord-dokka-partial-configure")
}

setup(P.ComponentDiscord)

configJavaCompileWithModule("simbot.component.discord.model")
apply(plugin = "simbot-discord-multiplatform-maven-publish")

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

    @OptIn(ExperimentalWasmDsl::class)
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
            api(project(":simbot-component-discord-common"))
            api(libs.kotlinx.serialization.json)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
