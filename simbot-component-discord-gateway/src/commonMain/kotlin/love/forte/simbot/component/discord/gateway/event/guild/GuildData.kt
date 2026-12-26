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

package love.forte.simbot.component.discord.gateway.event.guild

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.channel.Channel
import love.forte.simbot.component.discord.model.guild.GuildMember
import love.forte.simbot.component.discord.model.user.User
import love.forte.simbot.component.discord.model.voice.VoiceState

/**
 * The guild details available when the bot connects, joins a guild or regains access to one.
 *
 * See [Guild Create](https://docs.discord.com/developers/events/gateway-events#guild-create).
 *
 * An unavailable guild may include only its ID and the unavailable flag.
 */
@Serializable
public class GuildCreateData internal constructor(
    public val id: DiscordId,
    public val unavailable: Boolean? = null,
    public val name: String? = null,
    @SerialName("joined_at") public val joinedAt: String? = null,
    @SerialName("member_count") public val memberCount: Int? = null,
    public val large: Boolean? = null,
    public val members: List<GuildMember>? = null,
    public val channels: List<Channel>? = null,
    public val threads: List<Channel>? = null,
    @SerialName("voice_states") public val voiceStates: List<VoiceState>? = null
)

/**
 * The new member’s account, roles and guild ID.
 *
 * See [Guild Member Add](https://docs.discord.com/developers/events/gateway-events#guild-member-add).
 */
@Serializable
public class GuildMemberAddData internal constructor(
    @SerialName("guild_id") public val guildId: DiscordId,
    public val user: User,
    public val roles: List<DiscordId>,
    public val nick: String? = null,
    @SerialName("joined_at") public val joinedAt: String? = null
)

/**
 * The member’s current account and roles, along with any optional profile fields Discord sent.
 *
 * See [Guild Member Update](https://docs.discord.com/developers/events/gateway-events#guild-member-update).
 */
@Serializable
public class GuildMemberUpdateData internal constructor(
    @SerialName("guild_id") public val guildId: DiscordId,
    public val user: User,
    public val roles: List<DiscordId>,
    public val nick: String? = null,
    public val avatar: String? = null,
    public val pending: Boolean? = null
)

/**
 * The account that left or was removed and the ID of its former guild.
 *
 * See [Guild Member Remove](https://docs.discord.com/developers/events/gateway-events#guild-member-remove).
 */
@Serializable
public class GuildMemberRemoveData internal constructor(
    @SerialName("guild_id") public val guildId: DiscordId,
    public val user: User
)
