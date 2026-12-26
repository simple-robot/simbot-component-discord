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

import kotlinx.serialization.json.JsonElement
import love.forte.simbot.component.discord.gateway.Dispatch
import love.forte.simbot.component.discord.model.message.Message

/**
 * A message was posted in a channel.
 *
 * See [Message Create](https://docs.discord.com/developers/events/gateway-events#message-create).
 */
public class MessageCreate internal constructor(sequence: Long, raw: JsonElement, data: Message) :
    Dispatch<Message>(sequence, "MESSAGE_CREATE", data, raw)

/**
 * A message changed. Discord may include only the fields that changed.
 *
 * See [Message Update](https://docs.discord.com/developers/events/gateway-events#message-update).
 */
public class MessageUpdate internal constructor(sequence: Long, raw: JsonElement, data: MessageUpdateData) :
    Dispatch<MessageUpdateData>(sequence, "MESSAGE_UPDATE", data, raw)

/**
 * A message was deleted. The event identifies the message and its channel.
 *
 * See [Message Delete](https://docs.discord.com/developers/events/gateway-events#message-delete).
 */
public class MessageDelete internal constructor(sequence: Long, raw: JsonElement, data: MessageDeleteData) :
    Dispatch<MessageDeleteData>(sequence, "MESSAGE_DELETE", data, raw)

/**
 * Several messages were deleted from the same channel.
 *
 * See [Message Delete Bulk](https://docs.discord.com/developers/events/gateway-events#message-delete-bulk).
 */
public class MessageDeleteBulk internal constructor(sequence: Long, raw: JsonElement, data: MessageDeleteBulkData) :
    Dispatch<MessageDeleteBulkData>(sequence, "MESSAGE_DELETE_BULK", data, raw)

/**
 * A user added a reaction to a message.
 *
 * See [Message Reaction Add](https://docs.discord.com/developers/events/gateway-events#message-reaction-add).
 */
public class MessageReactionAdd internal constructor(sequence: Long, raw: JsonElement, data: ReactionData) :
    Dispatch<ReactionData>(sequence, "MESSAGE_REACTION_ADD", data, raw)

/**
 * A user removed a reaction from a message.
 *
 * See [Message Reaction Remove](https://docs.discord.com/developers/events/gateway-events#message-reaction-remove).
 */
public class MessageReactionRemove internal constructor(sequence: Long, raw: JsonElement, data: ReactionData) :
    Dispatch<ReactionData>(sequence, "MESSAGE_REACTION_REMOVE", data, raw)

/**
 * All reactions were removed from a message.
 *
 * See [Message Reaction Remove All](https://docs.discord.com/developers/events/gateway-events#message-reaction-remove-all).
 */
public class MessageReactionRemoveAll internal constructor(sequence: Long, raw: JsonElement, data: ReactionRemoveAllData) :
    Dispatch<ReactionRemoveAllData>(sequence, "MESSAGE_REACTION_REMOVE_ALL", data, raw)
