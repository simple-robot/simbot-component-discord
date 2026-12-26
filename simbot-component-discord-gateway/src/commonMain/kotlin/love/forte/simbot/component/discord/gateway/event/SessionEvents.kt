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

package love.forte.simbot.component.discord.gateway.event

import kotlinx.serialization.json.JsonElement
import love.forte.simbot.component.discord.gateway.Dispatch

/**
 * The first dispatch of a new session, with the bot account and the details needed to resume the session.
 *
 * See [Ready](https://docs.discord.com/developers/events/gateway-events#ready).
 */
public class Ready internal constructor(sequence: Long, raw: JsonElement, data: ReadyData) :
    Dispatch<ReadyData>(sequence, "READY", data, raw)

/**
 * Confirmation that Discord finished replaying the events missed during a disconnect.
 *
 * See [Resumed](https://docs.discord.com/developers/events/gateway-events#resumed).
 */
public class Resumed internal constructor(sequence: Long, raw: JsonElement, data: JsonElement) :
    Dispatch<JsonElement>(sequence, "RESUMED", data, raw)
