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
 * A Discord endpoint path template with literal segments and named parameters, independent of the API version.
 */
public class ApiPath private constructor(private val segments: List<Segment>) {
    private class Segment(val value: String, val variable: Boolean)

    /**
     * The path with named placeholders, safe to display without request values.
     */
    public val template: String = segments.joinToString("/", prefix = "/") {
        if (it.variable) "{${it.value}}" else it.value
    }

    private val names = segments.filter { it.variable }.map { it.value }.toSet()

    internal fun resolve(values: Array<out Pair<String, String>>): String {
        val bindings = values.toMap()
        require(bindings.size == values.size && bindings.keys == names) {
            "Expected exactly one value for each of $names"
        }
        return segments.joinToString("/", prefix = "/") {
            if (it.variable) {
                val raw = bindings.getValue(it.value)
                require(raw.isNotEmpty() && raw != "." && raw != ".." && raw.none(Char::isISOControl)) {
                    "Invalid path parameter ${it.value}"
                }
                raw.encodeURLPathPart()
            } else it.value
        }
    }

    override fun toString(): String = template

    /**
     * A builder for [ApiPath]. The order of the segments determines their order in the URL.
     */
    public class Builder internal constructor() {
        private val parts = mutableListOf<Segment>()

        public fun fixed(value: String) {
            require(value.matches(LITERAL) && value != "." && value != "..") { "Invalid literal segment" }
            parts.add(Segment(value, false))
        }

        public operator fun String.unaryPlus() {
            fixed(this)
        }

        // TODO 有必要这么检测吗？
        public fun variable(name: String) {
            require(name.matches(NAME) && parts.none { it.variable && it.value == name }) {
                "Invalid or duplicate parameter name"
            }
            parts.add(Segment(name, true))
        }

        internal fun build(): ApiPath {
            require(parts.isNotEmpty()) { "Empty API path" }
            return ApiPath(parts.toList())
        }
    }

    public companion object {
        private val LITERAL = Regex("[a-zA-Z0-9_@.~-]+")
        private val NAME = Regex("[a-zA-Z_][a-zA-Z0-9_]*")

        public fun build(block: Builder.() -> Unit): ApiPath = Builder().apply(block).build()
    }
}
