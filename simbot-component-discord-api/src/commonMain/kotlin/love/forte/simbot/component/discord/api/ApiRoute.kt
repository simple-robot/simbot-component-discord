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

/**
 * An endpoint with its path parameters filled in.
 *
 * [toPathString] includes the encoded values. [toString] shows only the path template.
 */
public class ApiRoute<out R : Any> internal constructor(
    public val metadata: ApiMetadata<R>,
    private val encodedPath: String
) {
    /**
     * The encoded path including a leading slash, without the API version or query.
     */
    public fun toPathString(): String = encodedPath

    override fun toString(): String = metadata.path.template
}
