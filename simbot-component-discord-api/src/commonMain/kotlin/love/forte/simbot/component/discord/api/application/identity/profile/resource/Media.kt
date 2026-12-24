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

package love.forte.simbot.component.discord.api.application.identity.profile.resource

import kotlinx.serialization.Serializable


/**
 * See [Media Structure](https://docs.discord.com/developers/resources/application-identity-profile#media-object-media-structure)
 *
 * @property url URL of the media asset
 *
 * @author ForteScarlet
 */
@OptIn(ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class Media private constructor(public val url: String) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Media) return false

        if (url != other.url) return false

        return true
    }

    override fun hashCode(): Int {
        return url.hashCode()
    }

    override fun toString(): String {
        return "Media(url='$url')"
    }
}
