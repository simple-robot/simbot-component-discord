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

package love.forte.simbot.component.discord.api

import io.ktor.http.*
import love.forte.simbot.suspendrunner.ST


/**
 * An executor for Discord APIs.
 *
 * @param R The basic execution response type.
 *
 * @author ForteScarlet
 */
public interface ApiClient<R : Any> {
    /**
     * The base url of the api.
     */
    public val baseUrl: Url

    // TODO token/auth, api version?

    /**
     * Execute the api and get the response.
     *
     * @throws DiscordApiExecutionException An error occurred during the execution of the API
     */
    @ST
    public suspend fun execute(api: DiscordApi<*>): R

    /**
     * Execute the api and get the result [AR] for [api].
     *
     * @throws DiscordApiExecutionException An error occurred during the execution of the API
     * @throws DiscordApiErrorResultException The result of the API response was not the expected successful outcome,
     * but rather an errorResult and a non-successful status code were obtained
     */
    @ST
    public suspend fun <AR : Any> executeData(api: DiscordApi<AR>): AR
}
