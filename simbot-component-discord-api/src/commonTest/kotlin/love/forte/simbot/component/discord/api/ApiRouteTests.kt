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

package love.forte.simbot.component.discord.api

import io.ktor.http.*
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import love.forte.simbot.component.discord.api.application.identity.profile.resource.ApplicationIdentityProfile
import love.forte.simbot.component.discord.api.application.identity.profile.resource.ProfileUpdate
import love.forte.simbot.component.discord.api.application.identity.profile.resource.UpdateApplicationIdentityProfileApi
import love.forte.simbot.component.discord.common.Discord
import love.forte.simbot.component.discord.common.toDiscordSnowflake
import kotlin.test.*

class ApiRouteTests {
    private val json = Discord.DefaultJson
    private val app = "123".toDiscordSnowflake()
    private val user = "456".toDiscordSnowflake()

    @Test
    fun independentBindings() {
        val first = UpdateApplicationIdentityProfileApi(app, user, "a/b%2F?#", username = "A")
        val second = UpdateApplicationIdentityProfileApi(app, user, "中文", username = "B")
        assertSame(first.route.metadata, second.route.metadata)
        assertEquals(HttpMethod.Patch, first.method)
        val prefix = "/applications/123/users/456/identities/"
        assertEquals("${prefix}a%2Fb%252F%3F%23/profile", first.route.toPathString())
        assertEquals("${prefix}%E4%B8%AD%E6%96%87/profile", second.route.toPathString())
        assertEquals("/applications/{application_id}/users/{user_id}/identities/{provider_issued_user_id}/profile", first.route.toString())
    }

    @Test
    fun invalidRoutes() {
        val meta = UpdateApplicationIdentityProfileApi.Metadata
        val appId = "application_id" to "1"
        val userId = "user_id" to "2"
        val external = "provider_issued_user_id" to "3"
        assertFailsWith<IllegalArgumentException> { meta.bind(appId, userId) }
        assertFailsWith<IllegalArgumentException> { meta.bind(appId, userId, external, appId) }
        assertFailsWith<IllegalArgumentException> { meta.bind(appId, userId, external, "extra" to "x") }
        for (value in listOf("", ".", "..", "\n")) {
            assertFailsWith<IllegalArgumentException> { meta.bind(appId, userId, external.first to value) }
        }
        assertFailsWith<IllegalArgumentException> { ApiPath.build { fixed("a/b") } }
        assertFailsWith<IllegalArgumentException> { ApiPath.build { variable("id"); variable("id") } }
        assertEquals("/applications/1/users/2/identities/3/profile", meta.bind(external, userId, appId).toPathString())
    }

    @Test
    fun patchContentAndStatus() {
        val api = UpdateApplicationIdentityProfileApi(app, user, "abc", username = "A")
        assertEquals("""{"username":"A"}""", api.body().content)
        val replace = UpdateApplicationIdentityProfileApi(app, user, "abc", data = buildJsonObject {})
        assertEquals("""{"data":{}}""", replace.body().content)
        val both = UpdateApplicationIdentityProfileApi(app, user, "abc", username = "A", data = buildJsonObject {})
        assertEquals("""{"username":"A","data":{}}""", both.body().content)
        val meta = api.route.metadata
        assertEquals(ProfileUpdate.Created(null), meta.decodeSuccess(201, null))
        assertEquals(ProfileUpdate.Created(null), meta.decodeSuccess(201, ""))
        assertEquals(ProfileUpdate.Updated, meta.decodeSuccess(204, null))
        assertFailsWith<DiscordApiExecutionException> { meta.decodeSuccess(200, null) }
    }

    @Test
    fun createdProfileBody() {
        val meta = UpdateApplicationIdentityProfileApi.Metadata
        val result = meta.decodeSuccess(201, """{"username":"A","data":{"primary":{"total_wins":8}},"extra":true}""")
        val profile = assertNotNull(assertIs<ProfileUpdate.Created>(result).profile)
        assertEquals("A", profile.username)
        assertEquals(JsonPrimitive(8), profile.data?.primary?.get("total_wins"))
        for (invalid in listOf("{", "null")) {
            assertFailsWith<kotlinx.serialization.SerializationException> {
                meta.decodeSuccess(201, invalid)
            }
        }
    }

    @Test
    fun profileDataSurvivesDecoding() {
        val profile = json.decodeFromString(ApplicationIdentityProfile.serializer(),
            """{"data":{"primary":{"total_wins":8},"dynamic":[{"type":2,"name":"wins","value":8}]}}""")
        assertEquals(JsonPrimitive(8), profile.data?.primary?.get("total_wins"))
        assertEquals(JsonPrimitive(8), profile.data?.dynamic?.single()?.get("value"))
    }
}
