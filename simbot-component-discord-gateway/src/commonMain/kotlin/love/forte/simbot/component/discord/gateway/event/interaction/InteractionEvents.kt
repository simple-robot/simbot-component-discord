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

package love.forte.simbot.component.discord.gateway.event.interaction

import kotlinx.serialization.json.JsonElement
import love.forte.simbot.component.discord.gateway.Dispatch

/**
 * An incoming interaction, such as a command, a button click, an autocomplete request or a modal submission.
 *
 * See [Interaction Create](https://docs.discord.com/developers/events/gateway-events#interaction-create).
 */
public class InteractionCreate internal constructor(sequence: Long, raw: JsonElement, data: InteractionCreateData) :
    Dispatch<InteractionCreateData>(sequence, "INTERACTION_CREATE", data, raw)
