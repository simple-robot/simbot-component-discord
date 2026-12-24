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

package love.forte.simbot.component.discord.model.voice

import kotlinx.serialization.Serializable

/**
 * Describes a Discord voice region available for voice or stage channels.
 *
 * See [Voice Region Object](https://docs.discord.com/developers/resources/voice#voice-region-object).
 *
 * @property id The unique voice region ID.
 * @property name The human-readable voice region name.
 * @property optimal Whether the region is closest to the current user's client.
 * @property deprecated Whether applications should avoid selecting this region.
 * @property custom Whether this is a custom region for an event or similar use.
 */
@Serializable
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public class VoiceRegion internal constructor(
    public val id: String,
    public val name: String,
    public val optimal: Boolean,
    public val deprecated: Boolean,
    public val custom: Boolean,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is VoiceRegion) return false

        if (id != other.id) return false
        if (name != other.name) return false
        if (optimal != other.optimal) return false
        if (deprecated != other.deprecated) return false
        if (custom != other.custom) return false

        return true
    }

    override fun hashCode(): Int {
        var result = id.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + optimal.hashCode()
        result = 31 * result + deprecated.hashCode()
        result = 31 * result + custom.hashCode()
        return result
    }

    override fun toString(): String =
        "VoiceRegion(id=$id, name=$name, optimal=$optimal)"
}
