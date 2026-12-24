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

package love.forte.simbot.component.discord.api.application.identity.profile.resource

import io.ktor.http.*
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import love.forte.simbot.component.discord.api.*
import love.forte.simbot.component.discord.common.DiscordId

internal val profilePath: ApiPath = ApiPath.build {
    +"applications"
    variable("application_id")
    +"users"
    variable("user_id")
    +"identities"
    variable("provider_issued_user_id")
    +"profile"
}

/**
 * The result of an application identity profile request that created or updated a profile.
 *
 * See [Update Application Identity Profile](https://docs.discord.com/developers/resources/application-identity-profile#update-application-identity-profile).
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public sealed class ProfileUpdate {
    /**
     * A newly created profile. [profile] is null if the HTTP 201 response had no body.
     */
    @WillBecomeValue
    public class Created(public val profile: ApplicationIdentityProfile?) : ProfileUpdate() {
        override fun equals(other: Any?): Boolean = other is Created && profile == other.profile

        override fun hashCode(): Int = profile.hashCode()

        override fun toString(): String = "Created(profile=$profile)"
    }

    /**
     * A successful update to an existing profile with no response body.
     */
    @WillBecomeValue
    public object Updated : ProfileUpdate() {
        override fun toString(): String = "Updated"
    }
}

/**
 * A request to create or update a user’s application identity profile.
 *
 * See [Update Application Identity Profile](https://docs.discord.com/developers/resources/application-identity-profile#update-application-identity-profile).
 *
 * Omitting `data` preserves the stored game stats. Supplying it replaces them.
 */
public class UpdateApplicationIdentityProfileApi(
    applicationId: DiscordId,
    userId: DiscordId,
    providerIssuedUserId: String,
    username: String? = null,
    data: JsonObject? = null
) : DiscordApi<ProfileUpdate> {
    init {
        require(username != null || data != null) { "Provide username or data" }
    }

    override val route: ApiRoute<ProfileUpdate> = bind(
        "application_id" to applicationId.stringValue,
        "user_id" to userId.stringValue,
        "provider_issued_user_id" to providerIssuedUserId
    )

    @OptIn(ExperimentalValueClassesApi::class)
    @WillBecomeValue
    @Serializable
    private data class Body(
        @EncodeDefault(EncodeDefault.Mode.NEVER)
        val username: String? = null,
        @EncodeDefault(EncodeDefault.Mode.NEVER)
        val data: JsonObject? = null
    )

    private val patch = ApiBody.encodeJson(Body.serializer(), Body(username, data))

    override fun body(): ApiBody.Json = patch

    public companion object Metadata : ApiMetadata<ProfileUpdate>(HttpMethod.Patch, profilePath) {
        override fun decodeSuccess(status: Int, text: String?, json: Json): ProfileUpdate =
            when (status) {
                201 -> ProfileUpdate.Created(
                    text?.takeIf { it.isNotEmpty() }?.let {
                        json.decodeFromString(ApplicationIdentityProfile.serializer(), it)
                    }
                )

                204 -> ProfileUpdate.Updated
                else -> throw DiscordApiExecutionException("Unexpected profile update status $status", null)
            }
    }
}

/**
 * The profile linked to a user’s identity in the application.
 *
 * See [Application Identity Profile Object](https://docs.discord.com/developers/resources/application-identity-profile#application-identity-profile-object).
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class ApplicationIdentityProfile private constructor(
    public val username: String? = null,
    public val metadata: JsonObject? = null,
    public val data: ApplicationIdentityProfileData? = null,
)


/**
 * Game stats shown on the profile.
 *
 * See [Application Identity Profile Structure](https://docs.discord.com/developers/resources/application-identity-profile#application-identity-profile-object-application-identity-profile-structure).
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class ApplicationIdentityProfileData private constructor(
    public val primary: JsonObject? = null, // TODO
    public val dynamic: List<JsonObject>? = null
)

/**
 * Pre-configured fields meant to be generic across many games.
 *
 * See [Primary Profile Data Structure](https://docs.discord.com/developers/resources/application-identity-profile#primary-profile-data-object-primary-profile-data-structure)
 *
 * @property season TODO ...
 * TODO ...
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class PrimaryProfileData private constructor(
    public val season: String? = null,

    @SerialName("rank_name")
    public val rankName: String? = null,

    @SerialName("rank_image")
    public val rankImage: Media? = null,

    @SerialName("highest_rank")
    public val highestRank: String? = null
    
    // TODO ...
)
