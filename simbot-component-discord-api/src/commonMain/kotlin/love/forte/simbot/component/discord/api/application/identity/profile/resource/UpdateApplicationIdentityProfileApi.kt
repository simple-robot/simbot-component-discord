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
 * The outcome of a successful profile write.
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
public sealed class ProfileUpdate {
    /**
     * Discord created the profile. [profile] is null if the 201 response had no body.
     */
    @WillBecomeValue
    public class Created(public val profile: ApplicationIdentityProfile?) : ProfileUpdate() {
        override fun equals(other: Any?): Boolean = other is Created && profile == other.profile

        override fun hashCode(): Int = profile.hashCode()

        override fun toString(): String = "Created(profile=$profile)"
    }

    /**
     * Discord updated the existing profile and returned no content.
     */
    @WillBecomeValue
    public object Updated : ProfileUpdate() {
        override fun toString(): String = "Updated"
    }
}

/**
 * [Updates an application identity profile](https://docs.discord.com/developers/resources/application-identity-profile#update-application-identity-profile).
 *
 * Omitting [data] preserves the stored game stats. Providing it replaces all of them.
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

@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class ApplicationIdentityProfile private constructor(
    public val username: String? = null,
    public val metadata: JsonObject? = null,
    public val data: ApplicationIdentityProfileData? = null,
)


@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class ApplicationIdentityProfileData private constructor(
    public val primary: JsonObject? = null, // TODO
    public val dynamic: List<JsonObject>? = null
)
