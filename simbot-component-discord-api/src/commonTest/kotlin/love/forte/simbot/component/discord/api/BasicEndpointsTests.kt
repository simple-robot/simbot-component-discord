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

package love.forte.simbot.component.discord.api

import io.ktor.client.*
import io.ktor.client.engine.mock.*
import io.ktor.http.*
import kotlinx.coroutines.test.runTest
import love.forte.simbot.component.discord.api.channel.GetChannelApi
import love.forte.simbot.component.discord.api.gateway.GetGatewayBotApi
import love.forte.simbot.component.discord.api.message.CreateMessageApi
import love.forte.simbot.component.discord.api.message.DeleteMessageApi
import love.forte.simbot.component.discord.api.message.GetChannelMessageApi
import love.forte.simbot.component.discord.api.message.GetChannelMessagesApi
import love.forte.simbot.component.discord.api.user.GetCurrentUserApi
import love.forte.simbot.component.discord.common.toDiscordSnowflake
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class BasicEndpointsTests {
    private val channel = "12".toDiscordSnowflake()
    private val message = "34".toDiscordSnowflake()

    @Test
    fun botAndMessages() = runTest {
        val user = """{"id":"1","username":"test","discriminator":"0"}"""
        val body = """{"id":"34","channel_id":"12","author":$user,"content":"Hi","timestamp":"2026-01-01T00:00:00Z","type":0}"""
        val limit = """{"total":1000,"remaining":900,"reset_after":5000,"max_concurrency":1}"""
        val engine = MockEngine { request ->
            when (request.method to request.url.encodedPath.removePrefix("/api/v10")) {
                HttpMethod.Get to "/users/@me" -> respond(user)
                HttpMethod.Get to "/gateway/bot" ->
                    respond("""{"url":"wss://gateway.discord.gg","shards":2,"session_start_limit":$limit}""")
                HttpMethod.Get to "/channels/12" -> respond("""{"id":"12","type":0}""")
                HttpMethod.Post to "/channels/12/messages" -> {
                    assertEquals("""{"content":"Hi"}""", request.body.toByteArray().decodeToString())
                    respond(body)
                }
                HttpMethod.Get to "/channels/12/messages/34" -> respond(body)
                HttpMethod.Get to "/channels/12/messages" -> {
                    assertEquals("34", request.url.parameters["before"])
                    assertEquals("10", request.url.parameters["limit"])
                    respond("[$body]")
                }
                HttpMethod.Delete to "/channels/12/messages/34" -> respond("", HttpStatusCode.NoContent)
                else -> error("Unexpected request ${request.url}")
            }
        }
        HttpClient(engine).use { http ->
            val client = ApiClient(http) { token = "test" }
            assertEquals("test", client.execute(GetCurrentUserApi).username)
            assertEquals(5000L, client.execute(GetGatewayBotApi).sessionStartLimit.resetAfter)
            assertEquals(channel, client.execute(GetChannelApi(channel)).id)
            assertEquals(message, client.execute(CreateMessageApi(channel, "Hi")).id)
            assertEquals("Hi", client.execute(GetChannelMessageApi(channel, message)).content)
            assertEquals(message, client.execute(GetChannelMessagesApi(channel, 10, before = message)).single().id)
            client.execute(DeleteMessageApi(channel, message))
        }
    }

    @Test
    fun rejectsConflictingCursors() {
        assertFailsWith<IllegalArgumentException> { GetChannelMessagesApi(channel, limit = 101) }
        assertFailsWith<IllegalArgumentException> { GetChannelMessagesApi(channel, before = message, after = message) }
    }
}
