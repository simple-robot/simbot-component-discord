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
 * [Unavailable Guild Object](https://docs.discord.com/developers/resources/guild#unavailable-guild-object).
 *
 * Represents an offline guild or a guild whose complete data has not yet been
 * provided over Gateway.
 *
 * @property id The unavailable guild ID.
 * @property unavailable Whether the guild is unavailable because of an outage.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class UnavailableGuild internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    public val unavailable: Boolean? = null,
) {
    override fun equals(other: Any?): Boolean =
        this === other || other is UnavailableGuild &&
                arrayOf(id, unavailable).contentEquals(arrayOf(other.id, other.unavailable))

    override fun hashCode(): Int = arrayOf(id, unavailable).contentHashCode()

    override fun toString(): String =
        "UnavailableGuild(id=$id, unavailable=$unavailable)"
}
