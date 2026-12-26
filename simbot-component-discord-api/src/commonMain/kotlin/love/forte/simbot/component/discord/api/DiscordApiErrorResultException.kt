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

import kotlinx.coroutines.CopyableThrowable
import kotlinx.coroutines.ExperimentalCoroutinesApi


/**
 * An HTTP error with a Discord error code, message and any field-specific details in [errorResult].
 *
 * See [Error Messages](https://docs.discord.com/developers/reference#error-messages).
 */
@OptIn(ExperimentalCoroutinesApi::class)
public class DiscordApiErrorResultException : DiscordApiException, CopyableThrowable<DiscordApiErrorResultException> {
    public constructor(httpStatusCode: Int, errorResult: ErrorResult) : super() {
        this.httpStatusCode = httpStatusCode
        this.errorResult = errorResult
    }

    public constructor(httpStatusCode: Int, errorResult: ErrorResult, message: String?) : super(message) {
        this.httpStatusCode = httpStatusCode
        this.errorResult = errorResult
    }

    public constructor(httpStatusCode: Int, errorResult: ErrorResult, message: String?, cause: Throwable?) : super(
        message,
        cause
    ) {
        this.httpStatusCode = httpStatusCode
        this.errorResult = errorResult
    }

    public constructor(httpStatusCode: Int, errorResult: ErrorResult, cause: Throwable?) : super(cause) {
        this.httpStatusCode = httpStatusCode
        this.errorResult = errorResult
    }

    public val httpStatusCode: Int
    public val errorResult: ErrorResult

    override fun createCopy(): DiscordApiErrorResultException {
        return DiscordApiErrorResultException(httpStatusCode, errorResult, message, this)
    }
}
