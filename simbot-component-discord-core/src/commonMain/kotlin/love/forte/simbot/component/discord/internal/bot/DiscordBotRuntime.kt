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

package love.forte.simbot.component.discord.internal.bot

import love.forte.simbot.component.discord.api.gateway.GetGatewayBotApi
import love.forte.simbot.component.discord.bot.DiscordBot
import love.forte.simbot.component.discord.bot.DiscordBotConfiguration
import love.forte.simbot.component.discord.gateway.Dispatch
import love.forte.simbot.component.discord.internal.gateway.GatewayManager
import love.forte.simbot.event.Event
import love.forte.simbot.event.EventProcessor
import love.forte.simbot.event.pushAndCollect

internal class DiscordBotRuntime(
    private val bot: DiscordBot,
    configuration: DiscordBotConfiguration,
    private val processor: EventProcessor
) {
    private val gateway = GatewayManager(configuration, ::dispatch)

    suspend fun start() {
        val details = bot.apiClient.execute(GetGatewayBotApi)
        gateway.start(details)
    }

    suspend fun stop() {
        gateway.stop()
        bot.apiClient.close()
    }

    private suspend fun dispatch(dispatch: Dispatch<*>) {
        processor.pushAndCollect(mapEvent(dispatch))
    }

    private fun mapEvent(dispatch: Dispatch<*>): Event =
        TODO("Map ${dispatch.name} to a simbot event for this bot")
}
