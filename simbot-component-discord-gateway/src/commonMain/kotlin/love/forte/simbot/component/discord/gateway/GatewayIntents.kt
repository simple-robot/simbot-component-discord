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

package love.forte.simbot.component.discord.gateway

/**
 * Each intent selects a group of Gateway events. Privileged intents must also be enabled in the Developer Portal.
 *
 * See [List of Intents](https://docs.discord.com/developers/events/gateway#list-of-intents).
 */
public enum class GatewayIntent(public val bit: Long, public val privileged: Boolean = false) {
    GUILDS(1L shl 0),
    GUILD_MEMBERS(1L shl 1, true),
    GUILD_MODERATION(1L shl 2),
    GUILD_EXPRESSIONS(1L shl 3),
    GUILD_INTEGRATIONS(1L shl 4),
    GUILD_WEBHOOKS(1L shl 5),
    GUILD_INVITES(1L shl 6),
    GUILD_VOICE_STATES(1L shl 7),
    GUILD_PRESENCES(1L shl 8, true),
    GUILD_MESSAGES(1L shl 9),
    GUILD_MESSAGE_REACTIONS(1L shl 10),
    GUILD_MESSAGE_TYPING(1L shl 11),
    DIRECT_MESSAGES(1L shl 12),
    DIRECT_MESSAGE_REACTIONS(1L shl 13),
    DIRECT_MESSAGE_TYPING(1L shl 14),
    MESSAGE_CONTENT(1L shl 15, true),
    GUILD_SCHEDULED_EVENTS(1L shl 16),
    AUTO_MODERATION_CONFIGURATION(1L shl 20),
    AUTO_MODERATION_EXECUTION(1L shl 21),
    GUILD_MESSAGE_POLLS(1L shl 24),
    DIRECT_MESSAGE_POLLS(1L shl 25),
}

/**
 * The bit field sent with Identify. Adding or removing an intent preserves unknown bits.
 *
 * See [Gateway Intents](https://docs.discord.com/developers/events/gateway#gateway-intents).
 */
public data class GatewayIntents(public val bits: Long) {
    public constructor(vararg intents: GatewayIntent) : this(intents.fold(0L) { bits, intent -> bits or intent.bit })

    public operator fun contains(intent: GatewayIntent): Boolean = bits and intent.bit != 0L

    public operator fun plus(intent: GatewayIntent): GatewayIntents = GatewayIntents(bits or intent.bit)

    public operator fun minus(intent: GatewayIntent): GatewayIntents = GatewayIntents(bits and intent.bit.inv())
}
