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

package love.forte.simbot.component.discord.api.channel

import io.ktor.http.*
import love.forte.simbot.component.discord.api.ApiPath
import love.forte.simbot.component.discord.api.ApiRoute
import love.forte.simbot.component.discord.api.DiscordApi
import love.forte.simbot.component.discord.api.JsonApiMetadata
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.channel.Channel

private val path = ApiPath.build {
    +"channels"
    variable("channel_id")
}

/**
 * A request for the channel with the given ID.
 *
 * See [Get Channel](https://docs.discord.com/developers/resources/channel#get-channel).
 */
public class GetChannelApi(channelId: DiscordId) : DiscordApi<Channel> {
    override val route: ApiRoute<Channel> = bind("channel_id" to channelId.stringValue)

    public companion object Metadata :
        JsonApiMetadata<Channel>(HttpMethod.Get, path, Channel.serializer())
}
