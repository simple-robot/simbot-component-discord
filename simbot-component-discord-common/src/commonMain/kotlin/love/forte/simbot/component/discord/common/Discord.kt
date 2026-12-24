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

package love.forte.simbot.component.discord.common

import kotlinx.serialization.json.Json

/**
 * Shared defaults for the Discord API URL and JSON format.
 */
public object Discord {

    /**
     * [API Reference](https://docs.discord.com/developers/reference),
     * the Base URL (without version number).
     */
    public const val BASE_URL: String = "https://discord.com/api"

    /**
     * A default JSON serializer for Discord component.
     */
    public val DefaultJson: Json = Json {
        isLenient = true
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

}
