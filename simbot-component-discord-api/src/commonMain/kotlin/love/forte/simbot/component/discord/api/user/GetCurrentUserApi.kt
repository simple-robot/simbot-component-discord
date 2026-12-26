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

package love.forte.simbot.component.discord.api.user

import io.ktor.http.*
import love.forte.simbot.component.discord.api.ApiPath
import love.forte.simbot.component.discord.api.ApiRoute
import love.forte.simbot.component.discord.api.DiscordApi
import love.forte.simbot.component.discord.api.JsonApiMetadata
import love.forte.simbot.component.discord.model.user.User

private val path = ApiPath.build {
    +"users"
    +"@me"
}

/**
 * A request for the user account associated with the bot token.
 *
 * See [Get Current User](https://docs.discord.com/developers/resources/user#get-current-user).
 */
public object GetCurrentUserApi : DiscordApi<User> {
    override val route: ApiRoute<User> = Metadata.bind()

    public object Metadata :
        JsonApiMetadata<User>(HttpMethod.Get, path, User.serializer())
}
