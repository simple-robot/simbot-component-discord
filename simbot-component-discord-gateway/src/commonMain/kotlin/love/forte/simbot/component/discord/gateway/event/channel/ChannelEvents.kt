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

package love.forte.simbot.component.discord.gateway.event.channel

import kotlinx.serialization.json.JsonElement
import love.forte.simbot.component.discord.gateway.Dispatch
import love.forte.simbot.component.discord.model.channel.Channel

/**
 * Discord created a channel the bot can access.
 *
 * See [Channel Create](https://docs.discord.com/developers/events/gateway-events#channel-create).
 */
public class ChannelCreate internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "CHANNEL_CREATE", data, raw)

/**
 * A channel’s settings or other properties changed.
 *
 * See [Channel Update](https://docs.discord.com/developers/events/gateway-events#channel-update).
 */
public class ChannelUpdate internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "CHANNEL_UPDATE", data, raw)

/**
 * A channel was deleted.
 *
 * See [Channel Delete](https://docs.discord.com/developers/events/gateway-events#channel-delete).
 */
public class ChannelDelete internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "CHANNEL_DELETE", data, raw)

/**
 * A thread was created or the bot gained access to an existing thread.
 *
 * See [Thread Create](https://docs.discord.com/developers/events/gateway-events#thread-create).
 */
public class ThreadCreate internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "THREAD_CREATE", data, raw)

/**
 * A thread changed, for example when someone archived it.
 *
 * See [Thread Update](https://docs.discord.com/developers/events/gateway-events#thread-update).
 */
public class ThreadUpdate internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "THREAD_UPDATE", data, raw)

/**
 * A thread was deleted. Discord sends only a few channel fields, including the parent channel ID.
 *
 * See [Thread Delete](https://docs.discord.com/developers/events/gateway-events#thread-delete).
 */
public class ThreadDelete internal constructor(sequence: Long, raw: JsonElement, data: Channel) :
    Dispatch<Channel>(sequence, "THREAD_DELETE", data, raw)
