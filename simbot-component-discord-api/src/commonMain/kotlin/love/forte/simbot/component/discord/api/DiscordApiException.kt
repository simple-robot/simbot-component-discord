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

import io.ktor.http.*
import kotlinx.coroutines.CopyableThrowable
import kotlinx.coroutines.ExperimentalCoroutinesApi
import love.forte.simbot.component.discord.model.RateLimitResponse

/**
 * The base exception for failures while sending a Discord request or processing its response.
 */
public sealed class DiscordApiException(
    message: String? = null,
    cause: Throwable? = null
) : RuntimeException(message, cause) {
    protected constructor(cause: Throwable?) : this(cause?.toString(), cause)
}

/**
 * An HTTP error with response headers and optional rate limit details.
 *
 * See [HTTP Response Codes](https://docs.discord.com/developers/topics/opcodes-and-status-codes#http-http-response-codes).
 *
 * For HTTP 429, [headers] and [rateLimit] can help the caller decide when to retry.
 */
@OptIn(ExperimentalCoroutinesApi::class)
public class DiscordApiHttpException(
    public val status: HttpStatusCode,
    public val headers: Headers,
    public val rateLimit: RateLimitResponse? = null,
    cause: Throwable? = null
) : DiscordApiException("Discord returned HTTP $status", cause),
    CopyableThrowable<DiscordApiHttpException> {
    override fun createCopy(): DiscordApiHttpException = DiscordApiHttpException(status, headers, rateLimit, this)
}

/**
 * A failure to decode the body or interpret the status of a successful HTTP response.
 */
@OptIn(ExperimentalCoroutinesApi::class)
public class DiscordApiDecodeException(
    public val status: HttpStatusCode,
    public val route: ApiRoute<*>,
    cause: Throwable
) : DiscordApiException("Cannot decode HTTP $status for $route", cause),
    CopyableThrowable<DiscordApiDecodeException> {
    override fun createCopy(): DiscordApiDecodeException = DiscordApiDecodeException(status, route, this)
}
