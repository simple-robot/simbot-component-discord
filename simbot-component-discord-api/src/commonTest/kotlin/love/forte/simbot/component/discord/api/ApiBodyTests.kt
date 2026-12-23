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

import io.ktor.client.request.forms.*
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertSame

class ApiBodyTests {
    private fun content(body: ApiBody): Any? = when (body) {
        ApiBody.Empty -> null
        is ApiBody.Json -> body.content
        is ApiBody.Outgoing -> body.content
    }

    @Test
    fun absentAndJsonNull() {
        val api = object : DiscordApi<Unit> {
            override val route: ApiRoute<Unit> get() = error("No route needed")
        }
        assertSame(ApiBody.Empty, api.body())
        assertNull(content(api.body()))
        assertEquals("null", content(ApiBody.json(null)))
        assertEquals("null", content(ApiBody.json(JsonNull)))
        assertEquals("null", content(ApiBody.encodeJson<String?>(null)))
        assertEquals("\"null\"", content(ApiBody.encodeJson("null")))
    }

    @Test
    fun jsonEncoding() {
        val text = """{"name":"Alice"}"""
        assertEquals(text, content(ApiBody.rawJson(text)))
        assertEquals(text, content(ApiBody.json(buildJsonObject { put("name", "Alice") })))
        assertEquals("\"{}\"", content(ApiBody.encodeJson("{}")))
        assertEquals("[1,null]", content(ApiBody.json(buildJsonArray { add(1); add(JsonNull) })))
        assertEquals("[]", content(ApiBody.encodeJson(ListSerializer(Int.serializer()), emptyList())))
    }

    @Test
    fun multipartIsPassedThrough() {
        val multipart = MultiPartFormDataContent(formData { append("payload_json", "{}") })
        assertSame(multipart, content(ApiBody.outgoing(multipart)))
    }
}
