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


const val SIMBOT_GROUP = "love.forte.simbot"

data class ProjectDeveloper(
    val id: String,
    val name: String,
    val email: String,
    val url: String,
)

data class ProjectLicense(
    val name: String,
    val url: String,
)

data class ProjectScm(
    val url: String,
    val connection: String,
    val developerConnection: String,
)

open class ProjectDetail(
    val group: String,
    val version: String,
    val description: String,
    val homepage: String,
    val developers: List<ProjectDeveloper>,
    val licenses: List<ProjectLicense>,
    val scm: ProjectScm,
)

/**
 * Project versions.
 */
@Suppress("unused", "MemberVisibilityCanBePrivate")
object P {
    object Simbot {
        const val GROUP = "love.forte.simbot"
    }

    object ComponentDiscord : ProjectDetail(
        group = "love.forte.simbot.component",
        version = if (isSnapshot()) "0.0.1-SNAPSHOT" else "0.0.1",
        description = "Simple Robot 框架下针对 Discord 的组件实现",
        homepage = "https://github.com/simple-robot/simbot-component-discord",
        developers = listOf(
            ProjectDeveloper("forte", "ForteScarlet", "ForteScarlet@163.com", "https://github.com/ForteScarlet"),
            ProjectDeveloper("forliy", "ForliyScarlet", "ForliyScarlet@163.com", "https://github.com/ForliyScarlet"),
        ),
        licenses = listOf(
            ProjectLicense("GNU GENERAL PUBLIC LICENSE, Version 3", "https://www.gnu.org/licenses/gpl-3.0-standalone.html"),
            ProjectLicense("GNU LESSER GENERAL PUBLIC LICENSE, Version 3", "https://www.gnu.org/licenses/lgpl-3.0-standalone.html"),
        ),
        scm = ProjectScm(
            url = "https://github.com/simple-robot/simbot-component-discord",
            connection = "scm:git:https://github.com/simple-robot/simbot-component-discord.git",
            developerConnection = "scm:git:ssh://git@github.com/simple-robot/simbot-component-discord.git",
        ),
    ) {
        const val GROUP = "love.forte.simbot.component"
        const val DESCRIPTION = "Simple Robot 框架下针对 Discord 的组件实现"
        const val HOMEPAGE = "https://github.com/simple-robot/simbot-component-discord"

        private const val BASE_VERSION = "0.0.1"
    }
}

private val _isSnapshot by lazy { initIsSnapshot() }

private fun initIsSnapshot(): Boolean {
    val property = System.getProperty("simbot.snapshot").toBoolean()
    val env = System.getenv(Env.IS_SNAPSHOT).toBoolean()

    return property || env
}

fun isSnapshot(): Boolean = _isSnapshot

fun isSimbotLocal(): Boolean = (System.getProperty("SIMBOT_LOCAL") ?: System.getenv("SIMBOT_LOCAL")).toBoolean()

fun Project.setup(projectDetail: ProjectDetail) {
    group = projectDetail.group
    version = projectDetail.version
    description = projectDetail.description
}
