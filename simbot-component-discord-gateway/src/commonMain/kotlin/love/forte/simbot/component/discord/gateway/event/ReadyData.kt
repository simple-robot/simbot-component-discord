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

package love.forte.simbot.component.discord.gateway.event

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.gateway.Shard
import love.forte.simbot.component.discord.model.guild.UnavailableGuild
import love.forte.simbot.component.discord.model.user.User

/**
 * Session details, the bot account and the guilds assigned to this connection.
 *
 * See [Ready](https://docs.discord.com/developers/events/gateway-events#ready).
 */
@Serializable
public class ReadyData internal constructor(
    @SerialName("v") public val version: Int,
    public val user: User,
    public val guilds: List<UnavailableGuild>,
    @SerialName("session_id") public val sessionId: String,
    @SerialName("resume_gateway_url") public val resumeGatewayUrl: String,
    public val application: ReadyApplication,
    @SerialName("shard") private val shardPair: List<Int>? = null
) {
    @kotlinx.serialization.Transient
    public val shard: Shard? = shardPair?.let {
        require(it.size == 2) { "Expected a shard ID and shard count" }
        Shard(it[0], it[1])
    }
}

/**
 * The application ID and flags included in the Ready event.
 *
 * See [Ready](https://docs.discord.com/developers/events/gateway-events#ready).
 */
@Serializable
public class ReadyApplication internal constructor(
    public val id: DiscordId,
    public val flags: Int? = null
)
