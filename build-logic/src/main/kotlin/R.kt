/*
 * Copyright (c) 2023-2024. ForteScarlet.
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

import org.gradle.api.Project

object Repositories {
    object Central {
        const val URL = "https://oss.sonatype.org/service/local/staging/deploy/maven2/"
        const val NEXUS_URL = "https://oss.sonatype.org/service/local/"
    }

    object Snapshot {
        const val URL = "https://oss.sonatype.org/content/repositories/snapshots/"
    }
}

data class SonatypeUserInfo(val username: String, val password: String)

private fun Project.configuredValue(name: String): String? {
    val envName = name.replace('.', '_').uppercase()
    val gradlePropertyName = name.substringBefore('.') + name.substringAfter('.').replaceFirstChar(Char::uppercase)
    return (findProperty(name) as? String)
        ?: (findProperty(gradlePropertyName) as? String)
        ?: System.getProperty(name)
        ?: System.getenv(envName)
}

val Project.sonatypeUserInfoOrNull: SonatypeUserInfo?
    get() {
        val username = configuredValue("sonatype.username") ?: return null
        val password = configuredValue("sonatype.password") ?: return null
        return SonatypeUserInfo(username, password)
    }
