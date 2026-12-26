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
import io.ktor.client.engine.*
import io.ktor.client.engine.mock.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import love.forte.simbot.component.discord.api.application.identity.profile.resource.ProfileUpdate
import love.forte.simbot.component.discord.api.application.identity.profile.resource.UpdateApplicationIdentityProfileApi
import love.forte.simbot.component.discord.common.toDiscordSnowflake
import kotlin.test.*

class ApiClientTests {
    private val api = UpdateApplicationIdentityProfileApi(
        "123".toDiscordSnowflake(), "456".toDiscordSnowflake(), "a/b", username = "Alice"
    )

    private fun client(engine: HttpClientEngine): ApiClient =
        ApiClient(HttpClient(engine) { expectSuccess = true }) { token = "secret" }

    @Test
    fun sendsBotRequest() = runTest {
        val engine = MockEngine { request ->
            assertEquals(HttpMethod.Patch, request.method)
            assertEquals(
                "https://discord.com/api/v10/applications/123/users/456/identities/a%2Fb/profile",
                request.url.toString()
            )
            assertEquals("Bot secret", request.headers[HttpHeaders.Authorization])
            assertTrue(request.headers[HttpHeaders.UserAgent]!!.startsWith("DiscordBot ("))
            assertEquals("""{"username":"Alice"}""", request.body.toByteArray().decodeToString())
            respond("", HttpStatusCode.NoContent)
        }
        assertSame(ProfileUpdate.Updated, client(engine).execute(api))
    }

    @Test
    fun rateLimitIsReturnedWithoutRetry() = runTest {
        val engine = MockEngine {
            respond(
                """{"message":"wait","retry_after":1.25,"global":true}""",
                HttpStatusCode.TooManyRequests,
                headersOf("Retry-After", "2")
            )
        }
        val client = client(engine)
        val failure = assertFailsWith<DiscordApiHttpException> { client.execute(api) }
        assertEquals(1, engine.requestHistory.size)
        val copy = failure.createCopy()
        assertSame(failure, copy.cause)
        assertEquals(1.25, copy.rateLimit?.retryAfter)
        assertEquals(true, copy.rateLimit?.global)
        assertEquals("2", copy.headers["Retry-After"])
        assertEquals(429, client.executeRaw(api).status.value)
        assertEquals(2, engine.requestHistory.size)
    }

    @Test
    fun distinguishesFailures() = runTest {
        val engine = MockEngine.create {
            addHandler { respond("""{"message":"bad","code":42}""", HttpStatusCode.BadRequest) }
            addHandler { respond("<html>", HttpStatusCode.BadGateway) }
            addHandler { respond("{", HttpStatusCode.Created) }
            addHandler { error("offline") }
            addHandler { throw CancellationException("stop") }
        }
        val client = client(engine)
        val error = assertFailsWith<DiscordApiErrorResultException> { client.execute(api) }
        assertEquals(42, error.createCopy().errorResult.code)
        assertSame(error, error.createCopy().cause)
        assertEquals(502, assertFailsWith<DiscordApiHttpException> { client.execute(api) }.status.value)
        val decode = assertFailsWith<DiscordApiDecodeException> { client.execute(api) }
        assertSame(api.route, decode.createCopy().route)
        assertSame(decode, decode.createCopy().cause)
        val execution = assertFailsWith<DiscordApiExecutionException> { client.execute(api) }
        assertSame(execution, execution.createCopy().cause)
        assertFailsWith<CancellationException> { client.execute(api) }
    }

    @Test
    fun anonymousEndpointAndSharedClient() = runTest {
        val endpoint = object : ApiMetadata<String>(HttpMethod.Get, ApiPath.build { +"test" }) {
            override val requiresBotToken = false
            override fun decodeSuccess(status: Int, text: String?, json: kotlinx.serialization.json.Json) = text!!
        }
        val request = object : DiscordApi<String> {
            override val route = endpoint.bind()
            override val parameters = parametersOf("key", "a b")
            override val headers = headersOf("X-Test", "yes")
        }
        val http = HttpClient(MockEngine {
            assertNull(it.headers[HttpHeaders.Authorization])
            assertEquals("a b", it.url.parameters["key"])
            assertEquals("yes", it.headers["X-Test"])
            respond("ok")
        })
        http.use {
            val first = ApiClient(http) { token = "secret" }
            first.close()
            assertFailsWith<IllegalStateException> { first.execute(request) }
            val observed = mutableListOf<HttpStatusCode>()
            val second = ApiClient(http) {
                token = "secret"
                onResponseHeaders = { route, status, _ ->
                    assertSame(request.route, route)
                    observed.add(status)
                }
            }
            assertEquals("ok", second.execute(request))
            assertEquals(listOf(HttpStatusCode.OK), observed)
            assertEquals("ok", ApiClient(http).executeRaw(request).bodyAsText())
            assertFailsWith<IllegalStateException> { ApiClient(http).execute(api) }
        }
    }
}
