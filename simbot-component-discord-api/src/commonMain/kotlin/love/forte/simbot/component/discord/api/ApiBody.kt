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

import io.ktor.http.content.*
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import love.forte.simbot.component.discord.common.Discord

/**
 * The body of a Discord HTTP request.
 *
 * See [HTTP API](https://docs.discord.com/developers/reference#http-api).
 *
 * [Empty] represents a request without a body. [Json] holds encoded JSON and [Outgoing] wraps Ktor content such as an [attachment upload](https://docs.discord.com/developers/reference#uploading-files).
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public sealed class ApiBody {
    /**
     * A request with no body or body content type.
     */
    @WillBecomeValue
    public object Empty : ApiBody() {
        override fun toString(): String = "Empty"
    }

    /**
     * A request body containing JSON text encoded for `application/json`.
     *
     * @property content The complete JSON document, including quotes around string values.
     */
    @WillBecomeValue
    public class Json internal constructor(public val content: String) : ApiBody() {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Json) return false

            if (content != other.content) return false

            return true
        }

        override fun hashCode(): Int {
            return content.hashCode()
        }

        override fun toString(): String {
            return "Json(content='$content')"
        }
    }

    /**
     * A request body whose content and content type come from Ktor’s [OutgoingContent].
     *
     * @property content The Ktor content for this attempt, such as a multipart upload.
     */
    @WillBecomeValue
    public class Outgoing internal constructor(public val content: OutgoingContent) : ApiBody() {
        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Outgoing) return false

            if (content != other.content) return false

            return true
        }

        override fun hashCode(): Int {
            return content.hashCode()
        }

        override fun toString(): String {
            return "Outgoing(content=$content)"
        }
    }

    companion {
        /**
         * Sends a JSON value. Both Kotlin null and [JsonNull] produce the JSON literal `null`.
         */
        public fun json(element: JsonElement?): Json = rawJson((element ?: JsonNull).toString())

        /**
         * Uses [Discord.DefaultJson] to encode [value]. A Kotlin string becomes a quoted JSON string.
         */
        public inline fun <reified T> encodeJson(value: T): Json =
            rawJson(Discord.DefaultJson.encodeToString(value))

        /**
         * Encodes [value] with the supplied [serializer] and [Discord.DefaultJson].
         */
        public fun <T> encodeJson(serializer: SerializationStrategy<T>, value: T): Json =
            rawJson(Discord.DefaultJson.encodeToString(serializer, value))

        /**
         * Uses [content] verbatim. The caller must supply a complete JSON document.
         */
        public fun rawJson(content: String): Json = Json(content)

        /**
         * Wraps Ktor content for one send attempt. Create fresh content for each upload.
         */
        public fun outgoing(content: OutgoingContent): Outgoing = Outgoing(content)
    }
}
