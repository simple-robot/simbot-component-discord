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

package love.forte.simbot.gradle

import org.jetbrains.kotlin.gradle.dsl.KotlinTargetContainerWithPresetFunctions
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

fun KotlinTargetContainerWithPresetFunctions.applyTier1(): List<KotlinNativeTarget> = buildList {
    add(macosArm64())
    add(iosSimulatorArm64())
    add(iosX64())
}

fun KotlinTargetContainerWithPresetFunctions.applyTier2(
    supportKtorServer: Boolean = false,
    supportKtorClient: Boolean = false,
    linuxArm64: Boolean = !supportKtorServer && !supportKtorClient,
): List<KotlinNativeTarget> = buildList {
    add(linuxX64())
    if (linuxArm64) add(linuxArm64())
    add(watchosSimulatorArm64())
    add(watchosArm64())
    add(tvosSimulatorArm64())
    add(tvosArm64())
    add(iosArm64())
}

@Suppress("DEPRECATION")
fun KotlinTargetContainerWithPresetFunctions.applyTier3(
    supportKtorServer: Boolean = false,
    supportKtorClient: Boolean = false,
    androidNativeArm32: Boolean = !supportKtorServer && !supportKtorClient,
    androidNativeArm64: Boolean = !supportKtorServer && !supportKtorClient,
    androidNativeX86: Boolean = !supportKtorServer && !supportKtorClient,
    androidNativeX64: Boolean = !supportKtorServer && !supportKtorClient,
    mingwX64: Boolean = !supportKtorServer,
    watchosDeviceArm64: Boolean = !supportKtorServer && !supportKtorClient,
): List<KotlinNativeTarget> = buildList {
    if (androidNativeArm32) add(androidNativeArm32())
    if (androidNativeArm64) add(androidNativeArm64())
    if (androidNativeX86) add(androidNativeX86())
    if (androidNativeX64) add(androidNativeX64())
    if (mingwX64) add(mingwX64())
    if (watchosDeviceArm64) add(watchosDeviceArm64())
}
