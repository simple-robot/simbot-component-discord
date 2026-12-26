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

package love.forte.simbot.component.discord.gateway.event.interaction

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.user.User

/**
 * The interaction ID, application, caller details and response token for an incoming interaction.
 *
 * See [Interaction Object](https://docs.discord.com/developers/interactions/receiving-and-responding#interaction-object).
 *
 * Keep the token out of logs.
 */
@Serializable
public class InteractionCreateData internal constructor(
    public val id: DiscordId,
    @SerialName("application_id") public val applicationId: DiscordId,
    public val type: Int,
    public val token: String,
    public val version: Int,
    public val data: JsonObject? = null,
    @SerialName("guild_id") public val guildId: DiscordId? = null,
    @SerialName("channel_id") public val channelId: DiscordId? = null,
    public val user: User? = null,
    public val member: JsonObject? = null,
    public val message: JsonObject? = null,
    public val locale: String? = null
)
