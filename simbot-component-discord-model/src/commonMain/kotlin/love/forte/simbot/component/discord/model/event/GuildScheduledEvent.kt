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

package love.forte.simbot.component.discord.model.event

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.user.User
import kotlin.jvm.JvmExposeBoxed
import kotlin.time.Instant

/**
 * Represents a voice, stage, or externally hosted event scheduled in a guild.
 *
 * See [Guild Scheduled Event Object](https://docs.discord.com/developers/resources/guild-scheduled-event#guild-scheduled-event-object).
 *
 * @property id The scheduled event ID.
 * @property guildId The guild that owns the event.
 * @property channelId The hosting channel ID, or null for external events.
 * @property creatorId The user that created the event.
 * @property name The event name.
 * @property description The event description.
 * @property scheduledStartTime When the event starts.
 * @property scheduledEndTime When the event ends.
 * @property privacyLevel Who can access the event.
 * @property status The event lifecycle status.
 * @property entityType Where the event is hosted.
 * @property entityId The Discord entity associated with the event.
 * @property entityMetadata Additional metadata for external events.
 * @property creator The event creator, when included.
 * @property userCount The subscriber count, when requested.
 * @property image The event cover image hash.
 * @property recurrenceRule The recurrence definition, when configured.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class GuildScheduledEvent internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    @SerialName("guild_id")
    @get:JvmExposeBoxed
    public val guildId: DiscordId,
    @SerialName("channel_id")
    @get:JvmExposeBoxed
    public val channelId: DiscordId?,
    @SerialName("creator_id")
    @get:JvmExposeBoxed
    public val creatorId: DiscordId? = null,
    public val name: String,
    public val description: String? = null,
    @SerialName("scheduled_start_time")
    public val scheduledStartTime: Instant,
    @SerialName("scheduled_end_time")
    public val scheduledEndTime: Instant?,
    @SerialName("privacy_level")
    @get:JvmExposeBoxed
    public val privacyLevel: GuildScheduledEventPrivacyLevel,
    @get:JvmExposeBoxed
    public val status: GuildScheduledEventStatus,
    @SerialName("entity_type")
    @get:JvmExposeBoxed
    public val entityType: GuildScheduledEventEntityType,
    @SerialName("entity_id")
    @get:JvmExposeBoxed
    public val entityId: DiscordId?,
    @SerialName("entity_metadata")
    public val entityMetadata: GuildScheduledEventEntityMetadata?,
    public val creator: User? = null,
    @SerialName("user_count")
    public val userCount: Int? = null,
    public val image: String? = null,
    @SerialName("recurrence_rule")
    public val recurrenceRule: GuildScheduledEventRecurrenceRule?,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is GuildScheduledEvent) return false

        if (id != other.id) return false
        if (guildId != other.guildId) return false
        if (channelId != other.channelId) return false
        if (creatorId != other.creatorId) return false
        if (name != other.name) return false
        if (description != other.description) return false
        if (scheduledStartTime != other.scheduledStartTime) return false
        if (scheduledEndTime != other.scheduledEndTime) return false
        if (privacyLevel != other.privacyLevel) return false
        if (status != other.status) return false
        if (entityType != other.entityType) return false
        if (entityId != other.entityId) return false
        if (entityMetadata != other.entityMetadata) return false
        if (creator != other.creator) return false
        if (userCount != other.userCount) return false
        if (image != other.image) return false
        if (recurrenceRule != other.recurrenceRule) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + guildId.hashCode()
        result = 31 * result + channelId.hashCode()
        result = 31 * result + creatorId.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + description.hashCode()
        result = 31 * result + scheduledStartTime.hashCode()
        result = 31 * result + scheduledEndTime.hashCode()
        result = 31 * result + privacyLevel.hashCode()
        result = 31 * result + status.hashCode()
        result = 31 * result + entityType.hashCode()
        result = 31 * result + entityId.hashCode()
        result = 31 * result + entityMetadata.hashCode()
        result = 31 * result + creator.hashCode()
        result = 31 * result + userCount.hashCode()
        result = 31 * result + image.hashCode()
        result = 31 * result + recurrenceRule.hashCode()
        return result
    }

    override fun toString(): String =
        "GuildScheduledEvent(id=$id, guildId=$guildId, name=$name, status=$status)"
}
