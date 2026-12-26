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

package love.forte.simbot.component.discord.gateway

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonObject
import love.forte.simbot.component.discord.gateway.event.channel.*
import love.forte.simbot.component.discord.gateway.event.guild.*
import love.forte.simbot.component.discord.gateway.event.interaction.InteractionCreate
import love.forte.simbot.component.discord.gateway.event.message.*
import love.forte.simbot.component.discord.gateway.event.user.UserUpdate
import kotlin.test.*

class DispatchTests {
    private val user = """{"id":"9","username":"A","discriminator":"0"}"""

    private fun event(name: String, body: String): Dispatch<*> {
        val frame = """{"op":0,"t":"$name","s":7,"d":$body}"""
        val event = assertIs<Dispatch<*>>(ReceivedSignal.decode(frame))
        assertEquals(name, event.name)
        assertEquals(7L, event.sequence)
        assertEquals(Json.parseToJsonElement(body), event.raw)
        return event
    }

    @Test
    fun intents() {
        val intents = GatewayIntents(GatewayIntent.GUILDS, GatewayIntent.GUILD_MESSAGES)
        val data = Json.parseToJsonElement(SendingSignal.Identify("token", intents, "Linux").encode())
        assertEquals(JsonPrimitive(513), data.jsonObject.getValue("d").jsonObject["intents"])
        val extra = GatewayIntents(1L shl 40) + GatewayIntent.MESSAGE_CONTENT
        assertTrue(GatewayIntent.MESSAGE_CONTENT in extra)
        assertEquals(1L shl 40, (extra - GatewayIntent.MESSAGE_CONTENT).bits)
        assertEquals(3, GatewayIntent.entries.count { it.privileged })
        assertEquals(GatewayIntent.entries.size, GatewayIntent.entries.distinctBy { it.bit }.size)
    }

    @Test
    fun channelsAndThreads() {
        val channel = """{"id":"12","type":0,"name":"chat"}"""
        assertEquals("chat", assertIs<ChannelCreate>(event("CHANNEL_CREATE", channel)).data.name)
        assertIs<ChannelUpdate>(event("CHANNEL_UPDATE", channel))
        assertIs<ChannelDelete>(event("CHANNEL_DELETE", channel))
        val thread = """{"id":"13","type":11,"parent_id":"12","guild_id":"1"}"""
        assertIs<ThreadCreate>(event("THREAD_CREATE", thread))
        assertIs<ThreadUpdate>(event("THREAD_UPDATE", thread))
        assertEquals("12", assertIs<ThreadDelete>(event("THREAD_DELETE", thread)).data.parentId?.stringValue)
    }

    @Test
    fun guildsAndMembers() {
        val unavailable = """{"id":"1","unavailable":true}"""
        assertEquals(true, assertIs<GuildCreate>(event("GUILD_CREATE", unavailable)).data.unavailable)
        assertIs<GuildDelete>(event("GUILD_DELETE", unavailable))
        val guild = """{"id":"1","channels":[{"id":"2","type":0}],"member_count":7}"""
        assertEquals(7, assertIs<GuildCreate>(event("GUILD_CREATE", guild)).data.memberCount)
        val member = """{"guild_id":"1","user":$user,"roles":["3"]}"""
        assertIs<GuildMemberAdd>(event("GUILD_MEMBER_ADD", member))
        assertIs<GuildMemberUpdate>(event("GUILD_MEMBER_UPDATE", member))
        assertIs<GuildMemberRemove>(event("GUILD_MEMBER_REMOVE", member))
        assertIs<UserUpdate>(event("USER_UPDATE", user))
    }

    @Test
    fun updatedGuild() {
        val body = """
            {
                "id":"1", "name":"Example", "icon":null, "splash":null, "discovery_splash":null,
                "owner_id":"2", "afk_channel_id":null, "afk_timeout":300, "verification_level":0,
                "default_message_notifications":0, "explicit_content_filter":0, "roles":[],
                "emojis":[], "features":[], "mfa_level":0, "application_id":null,
                "system_channel_id":null, "system_channel_flags":0, "rules_channel_id":null,
                "vanity_url_code":null, "description":null, "banner":null, "premium_tier":0,
                "preferred_locale":"en-US", "public_updates_channel_id":null, "nsfw_level":0,
                "premium_progress_bar_enabled":false, "safety_alerts_channel_id":null, "incidents_data":null
            }
        """
        assertEquals("Example", assertIs<GuildUpdate>(event("GUILD_UPDATE", body)).data.name)
    }

    @Test
    fun partialMessagesAndReactions() {
        val update = event("MESSAGE_UPDATE", """{"id":"5","channel_id":"1","edited_timestamp":null}""")
        assertIs<MessageUpdate>(update)
        assertEquals(JsonNull, update.raw.jsonObject["edited_timestamp"])
        assertFalse("content" in update.raw.jsonObject)
        val bulk = event("MESSAGE_DELETE_BULK", """{"ids":["2","3"],"channel_id":"1"}""")
        assertEquals(2, assertIs<MessageDeleteBulk>(bulk).data.ids.size)
        val reaction = """{"message_id":"5","channel_id":"1","user_id":"9","emoji":{"name":"⭐","id":null}}"""
        assertIs<MessageReactionAdd>(event("MESSAGE_REACTION_ADD", reaction))
        assertIs<MessageReactionRemove>(event("MESSAGE_REACTION_REMOVE", reaction))
        val all = event("MESSAGE_REACTION_REMOVE_ALL", """{"message_id":"5","channel_id":"1"}""")
        assertEquals("5", assertIs<MessageReactionRemoveAll>(all).data.messageId.stringValue)
    }

    @Test
    fun interactions() {
        val body = """{"id":"1","application_id":"2","type":2,"token":"secret","version":1,"data":{"name":"ping"}}"""
        val interaction = assertIs<InteractionCreate>(event("INTERACTION_CREATE", body))
        assertEquals(JsonPrimitive("ping"), interaction.data.data?.get("name"))
        assertFalse(interaction.data.toString().contains("secret"))
    }
}
