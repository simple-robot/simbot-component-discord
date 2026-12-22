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

package love.forte.simbot.component.discord.model.user

import kotlinx.serialization.Serializable

/**
 * [Collectibles](https://docs.discord.com/developers/resources/user#collectibles).
 *
 * Contains collectible cosmetics associated with a user.
 *
 * @property nameplate The user's nameplate, when equipped.
 */
@Serializable
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public class Collectibles internal constructor(
    public val nameplate: Nameplate? = null,
) {
    override fun equals(other: Any?): Boolean =
        this === other || other is Collectibles && arrayOf(nameplate).contentEquals(arrayOf(other.nameplate))

    override fun hashCode(): Int = arrayOf(nameplate).contentHashCode()

    override fun toString(): String =
        "Collectibles(nameplate=$nameplate)"
}
