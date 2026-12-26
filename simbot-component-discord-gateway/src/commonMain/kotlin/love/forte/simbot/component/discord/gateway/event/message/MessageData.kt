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

package love.forte.simbot.component.discord.gateway.event.message

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.emoji.Emoji
import love.forte.simbot.component.discord.model.user.User

/**
 * The message and channel IDs plus the message fields Discord included in this update.
 *
 * See [Message Update](https://docs.discord.com/developers/events/gateway-events#message-update).
 *
 * Check the dispatch’s raw JSON to distinguish an omitted field from an explicit null.
 */
@Serializable
public class MessageUpdateData internal constructor(
    public val id: DiscordId,
    @SerialName("channel_id") public val channelId: DiscordId,
    @SerialName("guild_id") public val guildId: DiscordId? = null,
    public val content: String? = null,
    public val author: User? = null,
    public val pinned: Boolean? = null,
    @SerialName("edited_timestamp") public val editedTimestamp: String? = null,
    public val attachments: List<JsonObject>? = null,
    public val embeds: List<JsonObject>? = null,
    public val components: List<JsonObject>? = null,
    public val flags: Int? = null
)

/**
 * Identifies the deleted message and the channel it belonged to.
 *
 * See [Message Delete](https://docs.discord.com/developers/events/gateway-events#message-delete).
 */
@Serializable
public class MessageDeleteData internal constructor(
    public val id: DiscordId,
    @SerialName("channel_id") public val channelId: DiscordId,
    @SerialName("guild_id") public val guildId: DiscordId? = null
)

/**
 * The channel ID and the IDs of the messages deleted together.
 *
 * See [Message Delete Bulk](https://docs.discord.com/developers/events/gateway-events#message-delete-bulk).
 */
@Serializable
public class MessageDeleteBulkData internal constructor(
    public val ids: List<DiscordId>,
    @SerialName("channel_id") public val channelId: DiscordId,
    @SerialName("guild_id") public val guildId: DiscordId? = null
)

/**
 * Identifies the user, message and emoji for both added and removed reactions.
 *
 * See [Message Reaction Add](https://docs.discord.com/developers/events/gateway-events#message-reaction-add).
 */
@Serializable
public class ReactionData internal constructor(
    @SerialName("message_id") public val messageId: DiscordId,
    @SerialName("user_id") public val userId: DiscordId,
    public val emoji: Emoji,
    @SerialName("channel_id") public val channelId: DiscordId,
    @SerialName("guild_id") public val guildId: DiscordId? = null,
    public val burst: Boolean? = null,
    public val type: Int? = null
)

/**
 * Identifies the message whose reactions were cleared.
 *
 * See [Message Reaction Remove All](https://docs.discord.com/developers/events/gateway-events#message-reaction-remove-all).
 */
@Serializable
public class ReactionRemoveAllData internal constructor(
    @SerialName("message_id") public val messageId: DiscordId,
    @SerialName("channel_id") public val channelId: DiscordId,
    @SerialName("guild_id") public val guildId: DiscordId? = null
)
