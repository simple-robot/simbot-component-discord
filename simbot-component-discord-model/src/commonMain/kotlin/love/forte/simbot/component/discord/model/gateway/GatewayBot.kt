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

package love.forte.simbot.component.discord.model.gateway

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Connection details and the recommended shard count for this bot.
 *
 * See [Get Gateway Bot](https://docs.discord.com/developers/events/gateway#get-gateway-bot-json-response).
 */
@Serializable
public class GatewayBot internal constructor(
    public val url: String,
    public val shards: Int,
    @SerialName("session_start_limit") public val sessionStartLimit: SessionStartLimit
)

/**
 * The bot’s session start quota, remaining starts, reset delay and concurrency limit.
 *
 * See [Session Start Limit Object](https://docs.discord.com/developers/events/gateway#session-start-limit-object).
 */
@Serializable
public class SessionStartLimit internal constructor(
    public val total: Int,
    public val remaining: Int,
    /**
     * Milliseconds until the session start limit resets.
     */
    @SerialName("reset_after") public val resetAfter: Long,
    @SerialName("max_concurrency") public val maxConcurrency: Int
)
