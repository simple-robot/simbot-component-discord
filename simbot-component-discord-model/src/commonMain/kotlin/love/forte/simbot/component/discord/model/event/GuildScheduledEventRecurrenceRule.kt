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

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.jvm.JvmExposeBoxed
import kotlin.time.Instant

/**
 * Describes a supported subset of iCalendar recurrence behavior for a guild
 * scheduled event.
 *
 * See [Guild Scheduled Event Recurrence Rule Object](https://docs.discord.com/developers/resources/guild-scheduled-event#guild-scheduled-event-recurrence-rule-object).
 *
 * @property start The beginning of the recurrence interval.
 * @property end The end of the recurrence interval.
 * @property frequency The base recurrence frequency.
 * @property interval The spacing between occurrences in frequency units.
 * @property byWeekday Specific weekdays on which the event recurs.
 * @property byNWeekday Specific weekdays within selected weeks of a month.
 * @property byMonth Specific months in which the event recurs.
 * @property byMonthDay Specific dates within a month.
 * @property byYearDay Specific dates within a year.
 * @property count The maximum number of occurrences.
 */
@OptIn(ExperimentalStdlibApi::class, ExperimentalValueClassesApi::class)
@Serializable
@WillBecomeValue
public class GuildScheduledEventRecurrenceRule internal constructor(
    public val start: Instant,
    public val end: Instant?,
    @get:JvmExposeBoxed
    public val frequency: RecurrenceRuleFrequency,
    public val interval: Int,
    @SerialName("by_weekday")
    public val byWeekday: List<RecurrenceRuleWeekday>?,
    @SerialName("by_n_weekday")
    public val byNWeekday: List<RecurrenceRuleNWeekday>?,
    @SerialName("by_month")
    public val byMonth: List<RecurrenceRuleMonth>?,
    @SerialName("by_month_day")
    public val byMonthDay: List<Int>?,
    @SerialName("by_year_day")
    public val byYearDay: List<Int>?,
    public val count: Int?,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is GuildScheduledEventRecurrenceRule) return false

        if (start != other.start) return false
        if (end != other.end) return false
        if (frequency != other.frequency) return false
        if (interval != other.interval) return false
        if (byWeekday != other.byWeekday) return false
        if (byNWeekday != other.byNWeekday) return false
        if (byMonth != other.byMonth) return false
        if (byMonthDay != other.byMonthDay) return false
        if (byYearDay != other.byYearDay) return false
        if (count != other.count) return false

        return true
    }

    override fun hashCode(): Int {
        var result = 1
        result = 31 * result + start.hashCode()
        result = 31 * result + end.hashCode()
        result = 31 * result + frequency.hashCode()
        result = 31 * result + interval.hashCode()
        result = 31 * result + byWeekday.hashCode()
        result = 31 * result + byNWeekday.hashCode()
        result = 31 * result + byMonth.hashCode()
        result = 31 * result + byMonthDay.hashCode()
        result = 31 * result + byYearDay.hashCode()
        result = 31 * result + count.hashCode()
        return result
    }

    override fun toString(): String =
        "GuildScheduledEventRecurrenceRule(start=$start, frequency=$frequency, " +
                "interval=$interval)"
}
