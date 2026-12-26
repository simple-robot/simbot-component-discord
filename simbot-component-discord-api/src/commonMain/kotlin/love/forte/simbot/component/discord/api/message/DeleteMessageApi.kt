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
import kotlinx.serialization.json.Json
import love.forte.simbot.component.discord.api.ApiMetadata
import love.forte.simbot.component.discord.api.ApiPath
import love.forte.simbot.component.discord.api.ApiRoute
import love.forte.simbot.component.discord.api.DiscordApi
import love.forte.simbot.component.discord.common.DiscordId

private val path = ApiPath.build {
    +"channels"
    variable("channel_id")
    +"messages"
    variable("message_id")
}

/**
 * A request to delete a message from a channel. Discord returns HTTP 204 on success.
 *
 * See [Delete Message](https://docs.discord.com/developers/resources/message#delete-message).
 */
public class DeleteMessageApi(
    channelId: DiscordId,
    messageId: DiscordId
) : DiscordApi<Unit> {
    override val route: ApiRoute<Unit> = bind("channel_id" to channelId.stringValue, "message_id" to messageId.stringValue)

    public companion object Metadata :
        ApiMetadata<Unit>(HttpMethod.Delete, path) {
        override fun decodeSuccess(status: Int, text: String?, json: Json) {
            require(status == 204) { "Expected HTTP 204, got $status" }
        }
    }
}
