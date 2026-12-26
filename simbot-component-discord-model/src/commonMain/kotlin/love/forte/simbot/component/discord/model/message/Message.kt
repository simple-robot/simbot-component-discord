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

package love.forte.simbot.component.discord.model.message

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.user.User

/**
 * Basic message fields shared by REST responses and Gateway events.
 *
 * See [Message Object](https://docs.discord.com/developers/resources/message#message-object).
 */
@Serializable
public class Message internal constructor(
    public val id: DiscordId,
    @SerialName("channel_id") public val channelId: DiscordId,
    public val author: User,
    /**
     * Discord can hide the text when the bot lacks the Message Content intent.
     */
    public val content: String,
    public val timestamp: String,
    public val type: Int,
    @SerialName("edited_timestamp") public val editedTimestamp: String? = null,
    @SerialName("guild_id") public val guildId: DiscordId? = null,
    @SerialName("webhook_id") public val webhookId: DiscordId? = null
)
