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

import kotlinx.serialization.json.JsonElement
import love.forte.simbot.component.discord.gateway.Dispatch
import love.forte.simbot.component.discord.model.guild.Guild
import love.forte.simbot.component.discord.model.guild.UnavailableGuild

/**
 * Discord sent the initial guild data, a guild became available again, or the bot joined a guild.
 *
 * See [Guild Create](https://docs.discord.com/developers/events/gateway-events#guild-create).
 */
public class GuildCreate internal constructor(sequence: Long, raw: JsonElement, data: GuildCreateData) :
    Dispatch<GuildCreateData>(sequence, "GUILD_CREATE", data, raw)

/**
 * A guild’s settings or other properties changed.
 *
 * See [Guild Update](https://docs.discord.com/developers/events/gateway-events#guild-update).
 */
public class GuildUpdate internal constructor(sequence: Long, raw: JsonElement, data: Guild) :
    Dispatch<Guild>(sequence, "GUILD_UPDATE", data, raw)

/**
 * A guild became unavailable or the bot left or was removed from it. Check the unavailable flag to tell these cases apart.
 *
 * See [Guild Delete](https://docs.discord.com/developers/events/gateway-events#guild-delete).
 */
public class GuildDelete internal constructor(sequence: Long, raw: JsonElement, data: UnavailableGuild) :
    Dispatch<UnavailableGuild>(sequence, "GUILD_DELETE", data, raw)

/**
 * A user joined a guild. Discord may also send this event for an existing member.
 *
 * See [Guild Member Add](https://docs.discord.com/developers/events/gateway-events#guild-member-add).
 */
public class GuildMemberAdd internal constructor(sequence: Long, raw: JsonElement, data: GuildMemberAddData) :
    Dispatch<GuildMemberAddData>(sequence, "GUILD_MEMBER_ADD", data, raw)

/**
 * A user left a guild or was kicked or banned.
 *
 * See [Guild Member Remove](https://docs.discord.com/developers/events/gateway-events#guild-member-remove).
 */
public class GuildMemberRemove internal constructor(sequence: Long, raw: JsonElement, data: GuildMemberRemoveData) :
    Dispatch<GuildMemberRemoveData>(sequence, "GUILD_MEMBER_REMOVE", data, raw)

/**
 * A guild member’s profile, roles or other details changed.
 *
 * See [Guild Member Update](https://docs.discord.com/developers/events/gateway-events#guild-member-update).
 */
public class GuildMemberUpdate internal constructor(sequence: Long, raw: JsonElement, data: GuildMemberUpdateData) :
    Dispatch<GuildMemberUpdateData>(sequence, "GUILD_MEMBER_UPDATE", data, raw)
