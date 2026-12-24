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

package love.forte.simbot.component.discord.model.emoji

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.user.User
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a custom or Unicode emoji. Reaction payloads can contain a null
 * name when a custom emoji has been deleted.
 *
 * See [Emoji Object](https://docs.discord.com/developers/resources/emoji#emoji-object).
 *
 * @property id The custom emoji ID, or null for a Unicode emoji.
 * @property name The emoji name or Unicode character.
 * @property roles IDs of roles allowed to use this emoji.
 * @property user The user that created this emoji, when included.
 * @property requireColons Whether the emoji must be wrapped in colons.
 * @property managed Whether the emoji is managed by an integration.
 * @property animated Whether the emoji is animated.
 * @property available Whether the emoji can currently be used.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class Emoji internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId?,
    public val name: String?,
    public val roles: List<DiscordId>? = null,
    public val user: User? = null,
    @SerialName("require_colons")
    public val requireColons: Boolean? = null,
    public val managed: Boolean? = null,
    public val animated: Boolean? = null,
    public val available: Boolean? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Emoji) return false

        if (id != other.id) return false
        if (name != other.name) return false
        if (roles != other.roles) return false
        if (user != other.user) return false
        if (requireColons != other.requireColons) return false
        if (managed != other.managed) return false
        if (animated != other.animated) return false
        if (available != other.available) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + roles.hashCode()
        result = 31 * result + user.hashCode()
        result = 31 * result + requireColons.hashCode()
        result = 31 * result + managed.hashCode()
        result = 31 * result + animated.hashCode()
        result = 31 * result + available.hashCode()
        return result
    }

    override fun toString(): String = "Emoji(id=$id, name=$name)"
}
