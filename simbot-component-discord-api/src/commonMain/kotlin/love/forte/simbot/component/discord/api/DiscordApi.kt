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

/**
 * A Discord REST request with a result of type [R]. The [route] identifies the endpoint and its path parameters.
 *
 * See [HTTP API](https://docs.discord.com/developers/reference#http-api).
 */
public interface DiscordApi<out R : Any> {
    public val route: ApiRoute<R>

    public val parameters: Parameters
        get() = Parameters.Empty

    public val headers: Headers
        get() = Headers.Empty

    /**
     * Returns the body for one send attempt. Requests without a body use [ApiBody.Empty].
     * If an upload consumes a stream, open a fresh stream for each attempt.
     */
    public fun body(): ApiBody = ApiBody.Empty

}

public val DiscordApi<*>.method: HttpMethod
    get() = route.metadata.method
