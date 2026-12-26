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
import kotlinx.serialization.builtins.ListSerializer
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
}

/**
 * A request for a page of messages from a channel.
 *
 * See [Get Channel Messages](https://docs.discord.com/developers/resources/message#get-channel-messages).
 *
 * Use at most one of `before`, `after` and `around` to position the page.
 */
public class GetChannelMessagesApi(
    channelId: DiscordId,
    limit: Int? = null,
    before: DiscordId? = null,
    after: DiscordId? = null,
    around: DiscordId? = null
) : DiscordApi<List<Message>> {
    override val route: ApiRoute<List<Message>> = Metadata.bind("channel_id" to channelId.stringValue)

    override val parameters: Parameters = Parameters.build {
        require(limit == null || limit in 1..100) { "Limit must be between 1 and 100" }
        require(listOfNotNull(before, after, around).size <= 1) { "Use only one message cursor" }
        limit?.let { append("limit", it.toString()) }
        before?.let { append("before", it.stringValue) }
        after?.let { append("after", it.stringValue) }
        around?.let { append("around", it.stringValue) }
    }

    public companion object Metadata :
        JsonApiMetadata<List<Message>>(HttpMethod.Get, path, ListSerializer(Message.serializer()))
}
