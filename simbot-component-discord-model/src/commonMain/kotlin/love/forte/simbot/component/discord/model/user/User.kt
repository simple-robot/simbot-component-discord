/*
 * Copyright (c) 2024. ForteScarlet.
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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import love.forte.simbot.component.discord.common.DiscordId
import kotlin.jvm.JvmExposeBoxed

/**
 * Represents a Discord account; optional fields depend on the request context
 * and granted OAuth2 scopes.
 *
 * See [User Object](https://docs.discord.com/developers/resources/user#user-object).
 *
 * @property id The user's Discord ID.
 * @property username The user's non-unique username.
 * @property discriminator The user's legacy Discord tag discriminator.
 * @property globalName The user's display name, when set.
 * @property avatar The user's avatar hash, when set.
 * @property bot Whether the user belongs to an OAuth2 application.
 * @property system Whether the user is an official Discord system user.
 * @property mfaEnabled Whether the user has two-factor authentication enabled.
 * @property banner The user's banner hash, when set.
 * @property accentColor The user's banner color as an integer.
 * @property locale The user's selected locale.
 * @property verified Whether the user's email address is verified.
 * @property email The user's email address, when available.
 * @property flags The user's account flags.
 * @property premiumType The user's Nitro subscription type.
 * @property publicFlags The user's public account flags.
 * @property avatarDecorationData Data for the user's avatar decoration.
 * @property collectibles Data for the user's collectibles.
 * @property primaryGuild The user's primary guild identity data.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class User internal constructor(
    @get:JvmExposeBoxed
    public val id: DiscordId,
    public val username: String,
    public val discriminator: String,
    @SerialName("global_name")
    public val globalName: String? = null,
    public val avatar: String? = null,
    public val bot: Boolean? = null,
    public val system: Boolean? = null,
    @SerialName("mfa_enabled")
    public val mfaEnabled: Boolean? = null,
    public val banner: String? = null,
    @SerialName("accent_color")
    public val accentColor: Int? = null,
    public val locale: String? = null,
    public val verified: Boolean? = null,
    public val email: String? = null,
    public val flags: Int? = null,
    @SerialName("premium_type")
    @get:JvmExposeBoxed
    public val premiumType: UserPremiumType? = null,
    @SerialName("public_flags")
    public val publicFlags: Int? = null,
    @SerialName("avatar_decoration_data")
    public val avatarDecorationData: AvatarDecorationData? = null,
    public val collectibles: Collectibles? = null,
    @SerialName("primary_guild")
    public val primaryGuild: UserPrimaryGuild? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is User) return false

        if (id != other.id) return false
        if (username != other.username) return false
        if (discriminator != other.discriminator) return false
        if (globalName != other.globalName) return false
        if (avatar != other.avatar) return false
        if (bot != other.bot) return false
        if (system != other.system) return false
        if (mfaEnabled != other.mfaEnabled) return false
        if (banner != other.banner) return false
        if (accentColor != other.accentColor) return false
        if (locale != other.locale) return false
        if (verified != other.verified) return false
        if (email != other.email) return false
        if (flags != other.flags) return false
        if (premiumType != other.premiumType) return false
        if (publicFlags != other.publicFlags) return false
        if (avatarDecorationData != other.avatarDecorationData) return false
        if (collectibles != other.collectibles) return false
        if (primaryGuild != other.primaryGuild) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + id.hashCode()
        result = 31 * result + username.hashCode()
        result = 31 * result + discriminator.hashCode()
        result = 31 * result + globalName.hashCode()
        result = 31 * result + avatar.hashCode()
        result = 31 * result + bot.hashCode()
        result = 31 * result + system.hashCode()
        result = 31 * result + mfaEnabled.hashCode()
        result = 31 * result + banner.hashCode()
        result = 31 * result + accentColor.hashCode()
        result = 31 * result + locale.hashCode()
        result = 31 * result + verified.hashCode()
        result = 31 * result + email.hashCode()
        result = 31 * result + flags.hashCode()
        result = 31 * result + premiumType.hashCode()
        result = 31 * result + publicFlags.hashCode()
        result = 31 * result + avatarDecorationData.hashCode()
        result = 31 * result + collectibles.hashCode()
        result = 31 * result + primaryGuild.hashCode()
        return result
    }

    override fun toString(): String =
        "User(id=$id, username=$username)"
}
