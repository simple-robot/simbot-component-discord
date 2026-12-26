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
import kotlinx.serialization.json.Json
import love.forte.simbot.component.discord.common.Discord

/**
 * The HTTP method, path template and rules for decoding a successful response from a Discord endpoint.
 */
public abstract class ApiMetadata<out R : Any>(
    public val method: HttpMethod,
    public val path: ApiPath
) {
    /**
     * Whether the client must send its bot token in the Authorization header.
     */
    public open val requiresBotToken: Boolean get() = true

    /**
     * Binds raw parameter values by name. Each name must occur exactly once.
     */
    public fun bind(vararg values: Pair<String, String>): ApiRoute<R> =
        ApiRoute(this, path.resolve(values))

    /**
     * Reads a successful response using [Discord.DefaultJson] unless the caller supplies another [json].
     * [text] is null when the response has no body.
     */
    public abstract fun decodeSuccess(status: Int, text: String?, json: Json = Discord.DefaultJson): R
}
