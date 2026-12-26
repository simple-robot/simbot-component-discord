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
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.json.Json

/**
 * Metadata for a Discord endpoint that returns JSON on success.
 *
 * The supplied deserializer converts the response body to [R]. An empty body is a decoding error.
 */
public open class JsonApiMetadata<R : Any>(
    method: HttpMethod,
    path: ApiPath,
    private val serializer: DeserializationStrategy<R>
) : ApiMetadata<R>(method, path) {
    override fun decodeSuccess(status: Int, text: String?, json: Json): R =
        json.decodeFromString(serializer, requireNotNull(text) { "Expected JSON from $path" })
}
