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

package love.forte.simbot.component.discord.model.channel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import kotlin.jvm.JvmExposeBoxed

/**
 * Defines a tag that can be applied to threads in forum and media channels.
 *
 * See [Forum Tag Object](https://docs.discord.com/developers/resources/channel#forum-tag-object).
 *
 * @property id The tag's Discord ID.
 * @property name The tag's name.
 * @property moderated Whether only members with MANAGE_THREADS can add or remove
 * the tag.
 * @property emojiId The custom emoji ID for the tag, when present.
 * @property emojiName The Unicode emoji name for the tag, when present.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class ForumTag internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    public val name: String,
    public val moderated: Boolean,
    @SerialName("emoji_id")
    @get:JvmExposeBoxed
    public val emojiId: DiscordId? = null,
    @SerialName("emoji_name")
    public val emojiName: String? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ForumTag) return false

        if (id != other.id) return false
        if (name != other.name) return false
        if (moderated != other.moderated) return false
        if (emojiId != other.emojiId) return false
        if (emojiName != other.emojiName) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + name.hashCode()
        result = 31 * result + moderated.hashCode()
        result = 31 * result + emojiId.hashCode()
        result = 31 * result + emojiName.hashCode()
        return result
    }

    override fun toString(): String =
        "ForumTag(id=$id, name=$name, moderated=$moderated)"
}
