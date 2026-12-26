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

package love.forte.simbot.component.discord.internal.gateway

import love.forte.simbot.component.discord.bot.DiscordBotConfiguration
import love.forte.simbot.component.discord.gateway.Dispatch
import love.forte.simbot.component.discord.gateway.Shard
import love.forte.simbot.component.discord.model.gateway.GatewayBot

internal class GatewayManager(
    private val configuration: DiscordBotConfiguration,
    private val onDispatch: suspend (Dispatch<*>) -> Unit
) {
    suspend fun start(details: GatewayBot) {
        TODO("Start shards within the session start limit and process events outside the socket reader")
    }

    suspend fun stop() {
        TODO("Stop reconnects and wait for each shard to close")
    }
}

internal class GatewaySession(val shard: Shard) {
    var sessionId: String? = null
    var resumeGatewayUrl: String? = null
    var sequence: Long? = null
}

internal class GatewayConnection(private val session: GatewaySession) {
    suspend fun run() {
        TODO("Connect, handle Hello, send heartbeats and identify or resume the session")
    }
}
