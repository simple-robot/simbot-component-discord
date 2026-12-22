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

import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.publish.maven.tasks.PublishToMavenRepository
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.bundling.Jar
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.maven
import org.gradle.kotlin.dsl.withType
import org.gradle.plugins.signing.Sign
import org.gradle.plugins.signing.SigningExtension

fun Project.configureDiscordMavenPublishing(javadocJar: TaskProvider<Jar>? = null) {
    val snapshot = version.toString().contains("SNAPSHOT", ignoreCase = true)
    val moduleName = name
    val sonatypeUserInfo = sonatypeUserInfoOrNull

    if (sonatypeUserInfo == null) {
        logger.warn("sonatype.username or sonatype.password is null, cannot configure Maven publishing credentials.")
    }

    extensions.configure<PublishingExtension> {
        repositories {
            maven {
                name = "sonatype"
                url = uri(if (snapshot) Repositories.Snapshot.URL else Repositories.Central.URL)
                credentials {
                    username = sonatypeUserInfo?.username
                    password = sonatypeUserInfo?.password
                }
            }
        }

        publications.withType<MavenPublication>().configureEach {
            configureDiscordPom(moduleName)
            javadocJar?.let { artifact(it) }
        }
    }

    configureDiscordSigning()

    tasks.withType<PublishToMavenRepository>().configureEach {
        mustRunAfter(tasks.withType<Sign>())
    }
}

private fun MavenPublication.configureDiscordPom(projectName: String) {
    pom {
        name.set(projectName)
        description.set(P.ComponentDiscord.description)
        url.set(P.ComponentDiscord.homepage)

        licenses {
            P.ComponentDiscord.licenses.forEach { licenseInfo ->
                license {
                    name.set(licenseInfo.name)
                    url.set(licenseInfo.url)
                    distribution.set("repo")
                }
            }
        }

        developers {
            P.ComponentDiscord.developers.forEach { developerInfo ->
                developer {
                    id.set(developerInfo.id)
                    name.set(developerInfo.name)
                    email.set(developerInfo.email)
                    url.set(developerInfo.url)
                }
            }
        }

        scm {
            url.set(P.ComponentDiscord.scm.url)
            connection.set(P.ComponentDiscord.scm.connection)
            developerConnection.set(P.ComponentDiscord.scm.developerConnection)
        }
    }
}

private fun Project.configureDiscordSigning() {
    val signing = extensions.findByType(SigningExtension::class.java) ?: return
    val signingKey = configuredProperty("signingInMemoryKey") ?: configuredProperty("gpg.secretKey")
    val signingPassword = configuredProperty("signingInMemoryKeyPassword")
        ?: configuredProperty("signing.password")
        ?: configuredProperty("gpg.password")

    if (signingKey != null) {
        signing.useInMemoryPgpKeys(signingKey, signingPassword)
    }

    val hasKeyRingFile = configuredProperty("signing.secretKeyRingFile") != null
    if (signingKey != null || hasKeyRingFile) {
        signing.sign(extensions.getByType(PublishingExtension::class.java).publications)
    }
}

private fun Project.configuredProperty(name: String): String? {
    val envName = name.replace('.', '_').replace(Regex("([a-z])([A-Z])"), "$1_$2").uppercase()
    return (findProperty(name) as? String)
        ?: System.getProperty(name)
        ?: System.getenv(envName)
}
