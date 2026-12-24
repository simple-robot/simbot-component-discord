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

package love.forte.simbot.component.discord.model.guild

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.permission.Permissions
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a named guild permission group. The everyone role has the same ID
 * as its guild, and role hierarchy is determined by position and ID.
 *
 * See [Role Object](https://docs.discord.com/developers/topics/permissions#role-object).
 *
 * @property id The role ID.
 * @property name The role name.
 * @property color The deprecated integer primary color.
 * @property colors The role's primary and optional enhanced colors.
 * @property hoist Whether the role is shown separately in the member list.
 * @property icon The role icon hash.
 * @property unicodeEmoji The role's Unicode emoji.
 * @property position The role position within the guild hierarchy.
 * @property permissions The role's permission bit field.
 * @property managed Whether the role is managed by an integration.
 * @property mentionable Whether members can mention this role.
 * @property tags The role's integration or subscription metadata.
 * @property flags Additional role capability flags.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class Role internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    public val name: String,
    public val color: Int,
    public val colors: RoleColors,
    public val hoist: Boolean,
    public val icon: String? = null,
    @SerialName("unicode_emoji")
    public val unicodeEmoji: String? = null,
    public val position: Int,
    @get:JvmExposeBoxed
    public val permissions: Permissions,
    public val managed: Boolean,
    public val mentionable: Boolean,
    public val tags: RoleTags? = null,
    @get:JvmExposeBoxed
    public val flags: RoleFlags,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Role) return false

        if (id != other.id) return false
        if (name != other.name) return false
        if (color != other.color) return false
        if (colors != other.colors) return false
        if (hoist != other.hoist) return false
        if (icon != other.icon) return false
        if (unicodeEmoji != other.unicodeEmoji) return false
        if (position != other.position) return false
        if (permissions != other.permissions) return false
        if (managed != other.managed) return false
        if (mentionable != other.mentionable) return false
        if (tags != other.tags) return false
        if (flags != other.flags) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + color.hashCode()
        result = 31 * result + colors.hashCode()
        result = 31 * result + hoist.hashCode()
        result = 31 * result + icon.hashCode()
        result = 31 * result + unicodeEmoji.hashCode()
        result = 31 * result + position.hashCode()
        result = 31 * result + permissions.hashCode()
        result = 31 * result + managed.hashCode()
        result = 31 * result + mentionable.hashCode()
        result = 31 * result + tags.hashCode()
        result = 31 * result + flags.hashCode()
        return result
    }

    override fun toString(): String =
        "Role(id=$id, name=$name, position=$position)"
}
