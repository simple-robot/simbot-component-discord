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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a question shown in onboarding or the Channels and Roles tab.
 *
 * See [Onboarding Prompt Structure](https://docs.discord.com/developers/resources/guild#guild-onboarding-object-onboarding-prompt-structure).
 *
 * @property id The prompt ID.
 * @property type The prompt display type.
 * @property options The selectable prompt options.
 * @property title The prompt title.
 * @property singleSelect Whether members may select only one option.
 * @property required Whether the prompt is required to complete onboarding.
 * @property inOnboarding Whether the prompt appears in the onboarding flow.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class OnboardingPrompt internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    @get:JvmExposeBoxed
    public val type: OnboardingPromptType,
    public val options: List<OnboardingPromptOption>,
    public val title: String,
    @SerialName("single_select")
    public val singleSelect: Boolean,
    public val required: Boolean,
    @SerialName("in_onboarding")
    public val inOnboarding: Boolean,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is OnboardingPrompt) return false

        if (id != other.id) return false
        if (type != other.type) return false
        if (options != other.options) return false
        if (title != other.title) return false
        if (singleSelect != other.singleSelect) return false
        if (required != other.required) return false
        if (inOnboarding != other.inOnboarding) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + type.hashCode()
        result = 31 * result + options.hashCode()
        result = 31 * result + title.hashCode()
        result = 31 * result + singleSelect.hashCode()
        result = 31 * result + required.hashCode()
        result = 31 * result + inOnboarding.hashCode()
        return result
    }

    override fun toString(): String =
        "OnboardingPrompt(id=$id, type=$type, title=$title)"
}
