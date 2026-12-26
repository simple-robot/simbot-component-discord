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

package love.forte.simbot.component.discord.api.message

import io.ktor.http.*
import love.forte.simbot.component.discord.api.ApiPath
import love.forte.simbot.component.discord.api.ApiRoute
import love.forte.simbot.component.discord.api.DiscordApi
import love.forte.simbot.component.discord.api.JsonApiMetadata
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.message.Message

private val path = ApiPath.build {
    +"channels"
    variable("channel_id")
    +"messages"
    variable("message_id")
}

/**
 * A request for a single message identified by its channel and message IDs.
 *
 * See [Get Channel Message](https://docs.discord.com/developers/resources/message#get-channel-message).
 */
public class GetChannelMessageApi(
    channelId: DiscordId,
    messageId: DiscordId
) : DiscordApi<Message> {
    override val route: ApiRoute<Message> = Metadata.bind("channel_id" to channelId.stringValue, "message_id" to messageId.stringValue)

    public companion object Metadata :
        JsonApiMetadata<Message>(HttpMethod.Get, path, Message.serializer())
}
