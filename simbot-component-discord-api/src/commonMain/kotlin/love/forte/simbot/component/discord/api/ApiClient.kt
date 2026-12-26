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
import io.ktor.client.plugins.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.serialization.SerializationException
import love.forte.simbot.component.discord.common.Discord
import love.forte.simbot.component.discord.model.RateLimitResponse
import love.forte.simbot.suspendrunner.ST

/**
 * Settings used when creating an [ApiClient].
 */
public class ApiClientConfiguration {
    /**
     * The bot token without the `Bot` prefix.
     *
     * See [Authentication](https://docs.discord.com/developers/reference#authentication).
     */
    public var token: String? = null

    /**
     * The base URL for REST requests, including the Discord API version.
     *
     * See [API Versioning](https://docs.discord.com/developers/reference#api-versioning).
     */
    public var baseUrl: Url = Url("${Discord.BASE_URL}/v10")
    /**
     * An optional callback that receives each response’s status and headers before the body is decoded.
     *
     * See [Rate Limit Headers](https://docs.discord.com/developers/topics/rate-limits#header-format).
     */
    public var onResponseHeaders: ((ApiRoute<*>, HttpStatusCode, Headers) -> Unit)? = null

    /**
     * The User-Agent header that identifies this client and its version to Discord.
     *
     * See [User Agent](https://docs.discord.com/developers/reference#user-agent).
     */
    public var userAgent: String = "DiscordBot (https://github.com/simple-robot/simbot-component-discord, 0.0.1)"
}

/**
 * An HTTP client for Discord REST requests.
 *
 * See [HTTP API](https://docs.discord.com/developers/reference#http-api).
 *
 * [execute] returns the decoded result. [executeRaw] returns the HTTP response. The caller decides when to retry.
 */
public class ApiClient private constructor(
    private val http: HttpClient,
    private val ownsClient: Boolean,
    config: ApiClientConfiguration
) : AutoCloseable {
    public val baseUrl: Url = config.baseUrl
    private val token = config.token
    private val userAgent = config.userAgent
    private val onResponseHeaders = config.onResponseHeaders
    private val lifetime = Job()

    /**
     * Creates a client that closes its HTTP client when [close] is called.
     */
    public constructor(configure: ApiClientConfiguration.() -> Unit = {}) :
        this(ApiClientConfiguration().apply(configure))

    private constructor(config: ApiClientConfiguration) : this(HttpClient(), true, config)

    /**
     * The caller keeps ownership of [httpClient].
     */
    public constructor(httpClient: HttpClient, configure: ApiClientConfiguration.() -> Unit = {}) :
        this(httpClient, false, ApiClientConfiguration().apply(configure))

    /**
     * Returns the decoded result or throws [DiscordApiException] if the request fails.
     */
    @ST
    public suspend fun <R : Any> execute(api: DiscordApi<R>): R {
        val response = executeRaw(api)
        val text = transport { response.bodyAsText() }.takeIf { it.isNotEmpty() }
        if (!response.status.isSuccess()) throw response.failure(text)
        return try {
            api.route.metadata.decodeSuccess(response.status.value, text)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            throw DiscordApiDecodeException(response.status, api.route, e)
        }
    }

    /**
     * Returns the HTTP response even when Discord reports an error, including HTTP 429.
     */
    @ST
    public suspend fun executeRaw(api: DiscordApi<*>): HttpResponse {
        check(lifetime.isActive) { "ApiClient is closed" }
        val authorization = if (api.route.metadata.requiresBotToken) {
            check(!token.isNullOrBlank()) { "A bot token is required for ${api.route}" }
            "Bot $token"
        } else null

        val response = transport {
            http.request {
                expectSuccess = false
                method = api.method
                url {
                    takeFrom(baseUrl)
                    encodedPath = baseUrl.encodedPath.trimEnd('/') + api.route.toPathString()
                    parameters.appendAll(api.parameters)
                }
                headers.appendAll(api.headers)
                headers[HttpHeaders.UserAgent] = userAgent
                if (authorization != null) headers[HttpHeaders.Authorization] = authorization
                when (val body = api.body()) {
                    ApiBody.Empty -> Unit
                    is ApiBody.Json -> {
                        contentType(ContentType.Application.Json)
                        setBody(body.content)
                    }
                    is ApiBody.Outgoing -> setBody(body.content)
                }
            }
        }
        onResponseHeaders?.invoke(api.route, response.status, response.headers)
        return response
    }

    private fun HttpResponse.failure(text: String?): DiscordApiException {
        if (status == HttpStatusCode.TooManyRequests) {
            return DiscordApiHttpException(status, headers, decodeError<RateLimitResponse>(text))
        }
        val error = decodeError<ErrorResult>(text) ?: return DiscordApiHttpException(status, headers)
        return DiscordApiErrorResultException(status.value, error, error.message)
    }

    private inline fun <reified T> decodeError(text: String?): T? = try {
        text?.let { Discord.DefaultJson.decodeFromString<T>(it) }
    } catch (_: SerializationException) {
        null
    }

    private inline fun <T> transport(block: () -> T): T = try {
        block()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        throw DiscordApiExecutionException(e)
    }

    /**
     * Stops accepting new requests. Requests already in progress can finish.
     */
    override fun close() {
        if (lifetime.complete() && ownsClient) http.close()
    }
}
