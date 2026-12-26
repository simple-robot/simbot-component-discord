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

package love.forte.simbot.component.discord.api.gateway

import io.ktor.http.*
import love.forte.simbot.component.discord.api.ApiPath
import love.forte.simbot.component.discord.api.ApiRoute
import love.forte.simbot.component.discord.api.DiscordApi
import love.forte.simbot.component.discord.api.JsonApiMetadata
import love.forte.simbot.component.discord.model.gateway.GatewayBot

private val path = ApiPath.build {
    +"gateway"
    +"bot"
}

/**
 * A request for the bot’s Gateway URL, recommended shard count and session start limits.
 *
 * See [Get Gateway Bot](https://docs.discord.com/developers/events/gateway#get-gateway-bot).
 */
public object GetGatewayBotApi : DiscordApi<GatewayBot> {
    override val route: ApiRoute<GatewayBot> = Metadata.bind()

    public object Metadata :
        JsonApiMetadata<GatewayBot>(HttpMethod.Get, path, GatewayBot.serializer())
}
