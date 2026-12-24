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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import love.forte.simbot.component.discord.model.guild.GuildMember
import kotlin.jvm.JvmExposeBoxed
import kotlin.time.Instant

/**
 * Represents a user's current guild voice connection and local or server-side
 * mute, deaf, video, stream, and stage speaking state.
 *
 * See [Voice State Object](https://docs.discord.com/developers/resources/voice#voice-state-object).
 *
 * @property guildId The guild ID, when included.
 * @property channelId The connected channel ID, or null when disconnected.
 * @property userId The user represented by this voice state.
 * @property member The user's guild member data, when included.
 * @property sessionId The voice session ID.
 * @property deaf Whether the user is server-deafened.
 * @property mute Whether the user is server-muted.
 * @property selfDeaf Whether the user is locally deafened.
 * @property selfMute Whether the user is locally muted.
 * @property selfStream Whether the user is streaming with Go Live.
 * @property selfVideo Whether the user's camera is enabled.
 * @property suppress Whether the user is denied permission to speak.
 * @property requestToSpeakTimestamp When the user requested to speak.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class VoiceState internal constructor(
    @SerialName("guild_id")
    @get:JvmExposeBoxed
    public val guildId: DiscordId? = null,
    @SerialName("channel_id")
    @get:JvmExposeBoxed
    public val channelId: DiscordId?,
    @SerialName("user_id")
    @get:JvmExposeBoxed
    public val userId: DiscordId,
    public val member: GuildMember? = null,
    @SerialName("session_id")
    public val sessionId: String,
    public val deaf: Boolean,
    public val mute: Boolean,
    @SerialName("self_deaf")
    public val selfDeaf: Boolean,
    @SerialName("self_mute")
    public val selfMute: Boolean,
    @SerialName("self_stream")
    public val selfStream: Boolean? = null,
    @SerialName("self_video")
    public val selfVideo: Boolean,
    public val suppress: Boolean,
    @SerialName("request_to_speak_timestamp")
    public val requestToSpeakTimestamp: Instant?,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is VoiceState) return false

        if (guildId != other.guildId) return false
        if (channelId != other.channelId) return false
        if (userId != other.userId) return false
        if (member != other.member) return false
        if (sessionId != other.sessionId) return false
        if (deaf != other.deaf) return false
        if (mute != other.mute) return false
        if (selfDeaf != other.selfDeaf) return false
        if (selfMute != other.selfMute) return false
        if (selfStream != other.selfStream) return false
        if (selfVideo != other.selfVideo) return false
        if (suppress != other.suppress) return false
        if (requestToSpeakTimestamp != other.requestToSpeakTimestamp) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + guildId.hashCode()
        result = 31 * result + channelId.hashCode()
        result = 31 * result + userId.hashCode()
        result = 31 * result + member.hashCode()
        result = 31 * result + sessionId.hashCode()
        result = 31 * result + deaf.hashCode()
        result = 31 * result + mute.hashCode()
        result = 31 * result + selfDeaf.hashCode()
        result = 31 * result + selfMute.hashCode()
        result = 31 * result + selfStream.hashCode()
        result = 31 * result + selfVideo.hashCode()
        result = 31 * result + suppress.hashCode()
        result = 31 * result + requestToSpeakTimestamp.hashCode()
        return result
    }

    override fun toString(): String =
        "VoiceState(userId=$userId, channelId=$channelId, sessionId=$sessionId)"
}
