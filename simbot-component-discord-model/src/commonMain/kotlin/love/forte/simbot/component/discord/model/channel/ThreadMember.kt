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

package love.forte.simbot.component.discord.model.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.guild.GuildMember
import kotlin.jvm.JvmExposeBoxed
import kotlin.time.Instant

/**
 * Represents a user's membership in a thread; IDs may be omitted by some
 * Gateway events.
 *
 * See [Thread Member Object](https://docs.discord.com/developers/resources/channel#thread-member-object).
 *
 * @property id The thread's Discord ID, when included by Discord.
 * @property userId The member's Discord ID, when included by Discord.
 * @property joinTimestamp When the user joined the thread.
 * @property flags Thread member flags.
 * @property member The associated guild member payload, when included.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class ThreadMember internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId? = null,
    @SerialName("user_id")
    @get:JvmExposeBoxed
    public val userId: DiscordId? = null,
    @SerialName("join_timestamp")
    public val joinTimestamp: Instant,
    public val flags: Int,
    public val member: GuildMember? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ThreadMember) return false

        if (id != other.id) return false
        if (userId != other.userId) return false
        if (joinTimestamp != other.joinTimestamp) return false
        if (flags != other.flags) return false
        if (member != other.member) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + userId.hashCode()
        result = 31 * result + joinTimestamp.hashCode()
        result = 31 * result + flags.hashCode()
        result = 31 * result + member.hashCode()
        return result
    }

    override fun toString(): String =
        "ThreadMember(id=$id, userId=$userId, joinTimestamp=$joinTimestamp)"
}
