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
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import love.forte.simbot.component.discord.api.*
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.message.Message

private val path = ApiPath.build {
    +"channels"
    variable("channel_id")
    +"messages"
}

/**
 * A request to post a text message in a channel. The result is the newly created message.
 *
 * See [Create Message](https://docs.discord.com/developers/resources/message#create-message).
 */
public class CreateMessageApi(
    channelId: DiscordId,
    content: String
) : DiscordApi<Message> {
    override val route: ApiRoute<Message> = bind("channel_id" to channelId.stringValue)

    private val payload = ApiBody.json(buildJsonObject { put("content", content) })

    override fun body(): ApiBody.Json = payload

    public companion object Metadata :
        JsonApiMetadata<Message>(HttpMethod.Post, path, Message.serializer())
}
