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

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonObject
import love.forte.simbot.component.discord.gateway.event.Ready
import love.forte.simbot.component.discord.gateway.event.Resumed
import love.forte.simbot.component.discord.gateway.event.message.MessageCreate
import love.forte.simbot.component.discord.gateway.event.message.MessageDelete
import love.forte.simbot.component.discord.gateway.event.message.MessageUpdate
import kotlin.test.*

class GatewayTests {
    private val user = """{"id":"1","username":"test","discriminator":"0"}"""

    private fun dispatch(name: String, data: String) =
        ReceivedSignal.decode("""{"op":0,"t":"$name","s":4294967296,"d":$data}""")

    @Test
    fun controlFrames() {
        val hello = ReceivedSignal.decode("""{"op":10,"d":{"heartbeat_interval":41250}}""")
        assertEquals(41250L, assertIs<ReceivedSignal.Hello>(hello).heartbeatIntervalMillis)
        assertSame(ReceivedSignal.HeartbeatRequest, ReceivedSignal.decode("""{"op":1,"d":null}"""))
        assertSame(ReceivedSignal.HeartbeatAck, ReceivedSignal.decode("""{"op":11}"""))
        assertSame(ReceivedSignal.Reconnect, ReceivedSignal.decode("""{"op":7}"""))
        assertFalse(assertIs<ReceivedSignal.InvalidSession>(ReceivedSignal.decode("""{"op":9,"d":false}""")).resumable)
        assertIs<ReceivedSignal.Unknown>(ReceivedSignal.decode("""{"op":999}"""))
        assertEquals("""{"op":1,"d":null}""", SendingSignal.Heartbeat(null).encode())
        assertEquals("""{"op":1,"d":42}""", SendingSignal.Heartbeat(42).encode())
    }

    @Test
    fun session() {
        val identify = SendingSignal.Identify("secret", 513, "Linux", Shard(1, 2))
        val frame = Json.parseToJsonElement(identify.encode()).jsonObject
        assertEquals(JsonPrimitive(2), frame["op"])
        val data = frame.getValue("d").jsonObject
        assertEquals("[1,2]", data["shard"].toString())
        assertEquals(JsonPrimitive(513), data["intents"])
        assertEquals(JsonPrimitive("secret"), data["token"])
        assertFalse(identify.toString().contains("secret"))
        val ready = dispatch("READY", """
            {"v":10,"user":$user,"session_id":"abc","resume_gateway_url":"wss://example.org",
             "guilds":[{"id":"8","unavailable":true}],"application":{"id":"1"},"shard":[1,2]}
        """)
        val event = assertIs<Ready>(ready)
        assertEquals(1, event.data.shard?.id)
        assertEquals("8", event.data.guilds.single().id.stringValue)
        val resume = SendingSignal.Resume("secret", event.data.sessionId, event.sequence)
        assertEquals("""{"op":6,"d":{"token":"secret","session_id":"abc","seq":4294967296}}""", resume.encode())
        assertIs<Resumed>(dispatch("RESUMED", "{}"))
    }

    @Test
    fun messagesAndUnknownEvents() {
        val ids = """"id":"34","channel_id":"12""""
        val created = dispatch("MESSAGE_CREATE", """
            {$ids,"author":$user,"type":0,"content":"Hi","timestamp":"2026-01-01T00:00:00Z","extra":true}
        """)
        assertEquals("Hi", assertIs<MessageCreate>(created).data.content)
        assertEquals(JsonPrimitive(true), created.raw.jsonObject["extra"])
        val update = assertIs<MessageUpdate>(dispatch("MESSAGE_UPDATE", "{$ids}"))
        assertNull(update.data.content)
        assertIs<MessageDelete>(dispatch("MESSAGE_DELETE", "{$ids}"))
        val unknown = assertIs<UnknownDispatch>(dispatch("FUTURE_EVENT", "[1]"))
        assertEquals("[1]", unknown.raw.toString())
        assertEquals(4294967296L, unknown.sequence)
    }
}
