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

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject


/**
 * Discord’s error code and message, with field-specific details when available.
 *
 * See [Error Messages](https://docs.discord.com/developers/reference#error-messages).
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class ErrorResult private constructor(
    public val code: Int,
    public val message: String,
    public val errors: JsonObject = EmptyJsonObject
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ErrorResult) return false

        if (code != other.code) return false
        if (message != other.message) return false
        if (errors != other.errors) return false

        return true
    }

    override fun hashCode(): Int {
        var result = code
        result = 31 * result + message.hashCode()
        result = 31 * result + errors.hashCode()
        return result
    }

    override fun toString(): String {
        return "ErrorResult(code=$code, message='$message', errors=$errors)"
    }
}

private val EmptyJsonObject = buildJsonObject { }
