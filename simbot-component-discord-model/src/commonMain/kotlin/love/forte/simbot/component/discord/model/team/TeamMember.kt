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

package love.forte.simbot.component.discord.model.team

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.user.User
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a user and their membership details in a Developer Portal team.
 *
 * See [Team Member Object](https://docs.discord.com/developers/topics/teams#data-models-team-member-object).
 *
 * @property membershipState The member's invitation state.
 * @property teamId The Discord ID of the team.
 * @property user The team member's user object.
 * @property role The member's team role.
 * @property permissions The member's permissions, when included by Discord.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class TeamMember internal constructor(
    @SerialName("membership_state")
    @get:JvmExposeBoxed
    public val membershipState: TeamMembershipState,
    @SerialName("team_id")
    @get:JvmExposeBoxed
    public val teamId: DiscordId,
    public val user: User,
    public val role: String,
    public val permissions: List<String>? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is TeamMember) return false

        if (membershipState != other.membershipState) return false
        if (teamId != other.teamId) return false
        if (user != other.user) return false
        if (role != other.role) return false
        if (permissions != other.permissions) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + membershipState.hashCode()
        result = 31 * result + teamId.hashCode()
        result = 31 * result + user.hashCode()
        result = 31 * result + role.hashCode()
        result = 31 * result + permissions.hashCode()
        return result
    }

    override fun toString(): String =
        "TeamMember(teamId=$teamId, userId=${user.id}, role=$role)"
}
