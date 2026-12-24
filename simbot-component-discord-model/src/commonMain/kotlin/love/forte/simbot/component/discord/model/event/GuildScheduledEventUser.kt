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

package love.forte.simbot.component.discord.model.event

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.guild.GuildMember
import love.forte.simbot.component.discord.model.user.User
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a user subscribed to a guild scheduled event.
 *
 * See [Guild Scheduled Event User Object](https://docs.discord.com/developers/resources/guild-scheduled-event#guild-scheduled-event-user-object).
 *
 * @property guildScheduledEventId The subscribed scheduled event ID.
 * @property user The subscribed user.
 * @property member The user's guild member data, when included.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class GuildScheduledEventUser internal constructor(
    @SerialName("guild_scheduled_event_id")
    @get:JvmExposeBoxed
    public val guildScheduledEventId: DiscordId,
    public val user: User,
    public val member: GuildMember? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is GuildScheduledEventUser) return false

        if (guildScheduledEventId != other.guildScheduledEventId) return false
        if (user != other.user) return false
        if (member != other.member) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + guildScheduledEventId.hashCode()
        result = 31 * result + user.hashCode()
        result = 31 * result + member.hashCode()
        return result
    }

    override fun toString(): String =
        "GuildScheduledEventUser(guildScheduledEventId=$guildScheduledEventId, " +
                "user=${user.id})"
}
