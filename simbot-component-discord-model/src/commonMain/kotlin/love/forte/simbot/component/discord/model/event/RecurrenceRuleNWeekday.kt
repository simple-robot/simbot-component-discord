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

package love.forte.simbot.component.discord.model.event

import kotlinx.serialization.Serializable

/**
 * Selects a weekday within a specific week of a month.
 *
 * See [Recurrence Rule N-Weekday Structure](https://docs.discord.com/developers/resources/guild-scheduled-event#guild-scheduled-event-recurrence-rule-object-guild-scheduled-event-recurrence-rule-nweekday-structure).
 *
 * @property n The one-based week number, from 1 through 5.
 * @property day The weekday within that week.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class RecurrenceRuleNWeekday internal constructor(
    public val n: Int,
    public val day: RecurrenceRuleWeekday,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is RecurrenceRuleNWeekday) return false

        if (n != other.n) return false
        if (day != other.day) return false

        return true
    }

    override fun hashCode(): Int = 31 * n + day.hashCode()

    override fun toString(): String = "RecurrenceRuleNWeekday(n=$n, day=$day)"
}
