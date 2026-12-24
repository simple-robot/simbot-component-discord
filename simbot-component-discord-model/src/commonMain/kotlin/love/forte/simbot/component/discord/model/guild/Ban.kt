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
import love.forte.simbot.component.discord.model.user.User

/**
 * Represents a user banned from a guild and the optional reason recorded for
 * that ban.
 *
 * See [Ban Object](https://docs.discord.com/developers/resources/guild#ban-object).
 *
 * @property reason The reason for the ban.
 * @property user The banned user.
 */
@Serializable
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public class Ban internal constructor(
    public val reason: String?,
    public val user: User,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Ban) return false

        if (reason != other.reason) return false
        if (user != other.user) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + reason.hashCode()
        result = 31 * result + user.hashCode()
        return result
    }

    override fun toString(): String = "Ban(user=${user.id}, reason=$reason)"
}
