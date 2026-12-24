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

import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import kotlin.jvm.JvmExposeBoxed

/**
 * A minimal guild representation used where Discord explicitly returns a
 * partial guild object, such as an application's associated support guild.
 *
 * See [Guild Object](https://docs.discord.com/developers/resources/guild#guild-object).
 *
 * @property id The guild ID.
 * @property name The guild name, when included.
 * @property icon The guild icon hash, when included.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class PartialGuild internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    public val name: String? = null,
    public val icon: String? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PartialGuild) return false

        if (id != other.id) return false
        if (name != other.name) return false
        if (icon != other.icon) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + icon.hashCode()
        return result
    }

    override fun toString(): String = "PartialGuild(id=$id, name=$name)"
}
