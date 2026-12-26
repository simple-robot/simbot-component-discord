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

package love.forte.simbot.component.discord.bot

import love.forte.simbot.bot.BotManager
import love.forte.simbot.component.discord.gateway.GatewayIntents

/**
 * The simbot manager for registering and looking up Discord bots.
 */
public interface DiscordBotManager : BotManager {
    override fun all(): Sequence<DiscordBot>

    public fun register(configuration: DiscordBotConfiguration): DiscordBot
}

/**
 * The bot token and Gateway intents used to start a Discord bot.
 *
 * Supply the token without the `Bot` prefix.
 */
public class DiscordBotConfiguration(
    public val token: String,
    public val intents: GatewayIntents
)
