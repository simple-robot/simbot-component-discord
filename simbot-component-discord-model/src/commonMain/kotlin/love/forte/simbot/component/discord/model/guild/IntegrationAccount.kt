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

package love.forte.simbot.component.discord.model.guild

import kotlinx.serialization.Serializable

/**
 * Identifies the external account associated with a guild integration.
 *
 * See [Integration Account Object](https://docs.discord.com/developers/resources/guild#integration-account-object).
 *
 * @property id The external account ID.
 * @property name The external account name.
 */
@Serializable
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public class IntegrationAccount internal constructor(
    public val id: String,
    public val name: String,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is IntegrationAccount) return false

        if (id != other.id) return false
        if (name != other.name) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + name.hashCode()
        return result
    }

    override fun toString(): String = "IntegrationAccount(id=$id, name=$name)"
}
