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

import love.forte.simbot.bot.Bot
import love.forte.simbot.bot.InheritanceBotApi
import love.forte.simbot.component.discord.DiscordComponent
import love.forte.simbot.component.discord.api.ApiClient

/**
 * A simbot bot for Discord. Its [apiClient] is shared by all Gateway shards.
 */
@OptIn(InheritanceBotApi::class)
public interface DiscordBot : Bot {
    override val component: DiscordComponent

    /**
     * All shards share this client. The bot closes it when the bot shuts down.
     */
    public val apiClient: ApiClient
}
