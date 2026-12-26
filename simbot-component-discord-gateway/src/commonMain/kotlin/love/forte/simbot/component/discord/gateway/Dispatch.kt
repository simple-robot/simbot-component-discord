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

package love.forte.simbot.component.discord.gateway

import kotlinx.serialization.json.*
import love.forte.simbot.component.discord.common.Discord
import love.forte.simbot.component.discord.gateway.event.Ready
import love.forte.simbot.component.discord.gateway.event.Resumed
import love.forte.simbot.component.discord.gateway.event.channel.*
import love.forte.simbot.component.discord.gateway.event.guild.*
import love.forte.simbot.component.discord.gateway.event.interaction.InteractionCreate
import love.forte.simbot.component.discord.gateway.event.message.*
import love.forte.simbot.component.discord.gateway.event.user.UserUpdate

/**
 * A Gateway event with a sequence number, an event name and a payload of type [D].
 *
 * See [Dispatch Events](https://docs.discord.com/developers/events/gateway#dispatch-events).
 *
 * The sequence is used in heartbeats and when resuming the session.
 */
public abstract class Dispatch<out D> internal constructor(
    public val sequence: Long,
    public val name: String,
    public val data: D,
    /**
     * The original d field, including fields omitted from [data].
     */
    public val raw: JsonElement
) : ReceivedSignal {
    final override val op: Int get() = Opcode.DISPATCH_CODE

    internal companion object {
        fun decode(frame: JsonObject): Dispatch<*> {
            val sequence = frame.getValue("s").jsonPrimitive.long
            val raw = frame.getValue("d")
            val json = Discord.DefaultJson
            return when (val name = frame.getValue("t").jsonPrimitive.content) {
                "READY" -> Ready(sequence, raw, json.decodeFromJsonElement(raw))
                "RESUMED" -> Resumed(sequence, raw, raw)
                "MESSAGE_CREATE" -> MessageCreate(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_UPDATE" -> MessageUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_DELETE" -> MessageDelete(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_DELETE_BULK" -> MessageDeleteBulk(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_REACTION_ADD" -> MessageReactionAdd(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_REACTION_REMOVE" -> MessageReactionRemove(sequence, raw, json.decodeFromJsonElement(raw))
                "MESSAGE_REACTION_REMOVE_ALL" -> MessageReactionRemoveAll(sequence, raw, json.decodeFromJsonElement(raw))
                "CHANNEL_CREATE" -> ChannelCreate(sequence, raw, json.decodeFromJsonElement(raw))
                "CHANNEL_UPDATE" -> ChannelUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                "CHANNEL_DELETE" -> ChannelDelete(sequence, raw, json.decodeFromJsonElement(raw))
                "THREAD_CREATE" -> ThreadCreate(sequence, raw, json.decodeFromJsonElement(raw))
                "THREAD_UPDATE" -> ThreadUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                "THREAD_DELETE" -> ThreadDelete(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_CREATE" -> GuildCreate(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_UPDATE" -> GuildUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_DELETE" -> GuildDelete(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_MEMBER_ADD" -> GuildMemberAdd(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_MEMBER_REMOVE" -> GuildMemberRemove(sequence, raw, json.decodeFromJsonElement(raw))
                "GUILD_MEMBER_UPDATE" -> GuildMemberUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                "INTERACTION_CREATE" -> InteractionCreate(sequence, raw, json.decodeFromJsonElement(raw))
                "USER_UPDATE" -> UserUpdate(sequence, raw, json.decodeFromJsonElement(raw))
                else -> UnknownDispatch(sequence, name, raw)
            }
        }
    }
}

/**
 * A Gateway event with an unrecognized name. Its [data] contains the original JSON payload.
 *
 * See [Gateway Payload Structure](https://docs.discord.com/developers/events/gateway-events#payload-structure).
 */
public class UnknownDispatch internal constructor(sequence: Long, name: String, raw: JsonElement) :
    Dispatch<JsonElement>(sequence, name, raw, raw)
