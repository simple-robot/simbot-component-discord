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

/**
 * A frame the bot receives from the Gateway.
 *
 * See [Receive Events](https://docs.discord.com/developers/events/gateway-events#receive-events).
 */
public sealed interface ReceivedSignal {
    public val op: Int

    /**
     * The Gateway greeting that specifies the heartbeat interval in milliseconds.
     *
     * See [Hello](https://docs.discord.com/developers/events/gateway-events#hello).
     */
    public class Hello(public val heartbeatIntervalMillis: Long) : ReceivedSignal {
        override val op: Int get() = Opcode.HELLO_CODE
    }

    /**
     * A request from Discord for an immediate heartbeat.
     *
     * See [Heartbeat Requests](https://docs.discord.com/developers/events/gateway#heartbeat-requests).
     */
    public object HeartbeatRequest : ReceivedSignal {
        override val op: Int get() = Opcode.HEARTBEAT_CODE
    }

    /**
     * Discord’s acknowledgement of a heartbeat from the bot.
     *
     * See [Heartbeat ACK](https://docs.discord.com/developers/events/gateway#heartbeat-interval-example-heartbeat-ack).
     */
    public object HeartbeatAck : ReceivedSignal {
        override val op: Int get() = Opcode.HEARTBEAT_ACK_CODE
    }

    /**
     * A request from Discord to reconnect and try to resume the current session.
     *
     * See [Reconnect](https://docs.discord.com/developers/events/gateway-events#reconnect).
     */
    public object Reconnect : ReceivedSignal {
        override val op: Int get() = Opcode.RECONNECT_CODE
    }

    /**
     * A notice that Discord has invalidated the session. [resumable] indicates whether the bot can try to resume it.
     *
     * See [Invalid Session](https://docs.discord.com/developers/events/gateway-events#invalid-session).
     */
    public class InvalidSession(public val resumable: Boolean) : ReceivedSignal {
        override val op: Int get() = Opcode.INVALID_SESSION_CODE
    }

    /**
     * A Gateway frame with an unrecognized opcode. [frame] contains the complete JSON object.
     *
     * See [Gateway Payload Structure](https://docs.discord.com/developers/events/gateway-events#payload-structure).
     */
    public class Unknown(override val op: Int, public val frame: JsonObject) : ReceivedSignal

    public companion object {
        public fun decode(text: String): ReceivedSignal {
            val frame = Discord.DefaultJson.parseToJsonElement(text).jsonObject
            return when (val op = frame.getValue("op").jsonPrimitive.int) {
                Opcode.HELLO_CODE -> Hello(
                    frame.getValue("d").jsonObject.getValue("heartbeat_interval").jsonPrimitive.long
                )
                Opcode.HEARTBEAT_CODE -> HeartbeatRequest
                Opcode.HEARTBEAT_ACK_CODE -> HeartbeatAck
                Opcode.RECONNECT_CODE -> Reconnect
                Opcode.INVALID_SESSION_CODE -> InvalidSession(frame.getValue("d").jsonPrimitive.boolean)
                Opcode.DISPATCH_CODE -> Dispatch.decode(frame)
                else -> Unknown(op, frame)
            }
        }
    }
}

/**
 * A command the bot can send to the Gateway.
 *
 * See [Send Events](https://docs.discord.com/developers/events/gateway-events#send-events).
 */
public sealed class SendingSignal(public val op: Int) {
    protected abstract fun data(): JsonElement

    public fun encode(): String = buildJsonObject {
        put("op", op)
        put("d", data())
    }.toString()

    /**
     * A heartbeat carrying the last dispatch sequence received by the bot, or null before the first dispatch.
     *
     * See [Heartbeat](https://docs.discord.com/developers/events/gateway-events#heartbeat).
     */
    public class Heartbeat(public val sequence: Long?) : SendingSignal(Opcode.HEARTBEAT_CODE) {
        override fun data(): JsonElement = JsonPrimitive(sequence)
    }

    /**
     * A command to start a Gateway session with the bot token, connection properties and requested intents.
     *
     * See [Identify](https://docs.discord.com/developers/events/gateway-events#identify).
     */
    public class Identify(
        private val token: String,
        public val intents: Long,
        public val os: String,
        public val shard: Shard? = null
    ) : SendingSignal(Opcode.IDENTIFY_CODE) {
        public constructor(token: String, intents: GatewayIntents, os: String, shard: Shard? = null) :
            this(token, intents.bits, os, shard)

        override fun data(): JsonObject = buildJsonObject {
            put("token", token)
            put("intents", intents)
            putJsonObject("properties") {
                put("os", os)
                put("browser", "simbot")
                put("device", "simbot")
            }
            shard?.let {
                putJsonArray("shard") {
                    add(it.id)
                    add(it.total)
                }
            }
        }
    }

    /**
     * A command to resume a Gateway session and replay events after the last received sequence.
     *
     * See [Resume](https://docs.discord.com/developers/events/gateway-events#resume).
     */
    public class Resume(
        private val token: String,
        public val sessionId: String,
        public val sequence: Long
    ) : SendingSignal(Opcode.RESUME_CODE) {
        override fun data(): JsonObject = buildJsonObject {
            put("token", token)
            put("session_id", sessionId)
            put("seq", sequence)
        }
    }
}

/**
 * The zero-based shard ID and the total number of shards for the bot.
 *
 * See [Sharding](https://docs.discord.com/developers/events/gateway#sharding).
 */
public class Shard(public val id: Int, public val total: Int) {
    init {
        require(id in 0 until total) { "Shard ID must be between zero and the shard count minus one" }
    }
}
