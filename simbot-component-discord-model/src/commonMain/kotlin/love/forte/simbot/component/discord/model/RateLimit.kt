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

package love.forte.simbot.component.discord.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * The [Rate Limits](https://discord.com/developers/docs/topics/rate-limits#rate-limits).
 *
 * Rate limits exist across Discord's APIs to prevent spam, abuse, and service overload.
 * Limits are applied to individual bots and users both on a per-route basis and globally.
 * Individuals are determined using a request's authentication—for example, a bot token for a bot.
 */
public interface RateLimit {
    /**
     * The number of requests that can be made
     *
     * @see RATE_LIMIT_LIMIT
     */
    public val limit: Int

    /**
     * The number of remaining requests that can be made
     *
     * @see RATE_LIMIT_REMAINING
     */
    public val remaining: Int

    /**
     * Epoch time (seconds since 00:00:00 UTC on January 1, 1970)
     * at which the rate limit resets
     *
     * @see RATE_LIMIT_RESET
     */
    public val reset: Int

    /**
     * Total time (in seconds) of when the current rate limit bucket will reset.
     * Can have decimals to match previous millisecond ratelimit precision
     *
     * @see RATE_LIMIT_RESET_AFTER
     */
    public val resetAfter: Double

    /**
     * A unique string denoting the rate limit being encountered
     * (non-inclusive of top-level resources in the path)
     *
     * @see RATE_LIMIT_BUCKET
     */
    public val bucket: String

    /**
     * Returned only on HTTP 429 responses if the rate limit encountered is the global rate limit (not per-route)
     *
     * @see RATE_LIMIT_GLOBAL
     */
    public val global: String

    /**
     * Returned only on HTTP 429 responses.
     * Value can be `user` (per bot or user limit), `global` (per bot or user global limit), or `shared` (per resource limit)
     *
     * @see RATE_LIMIT_SCOPE
     */
    public val scope: String

    companion {
        /**
         * The number of requests that can be made
         */
        public const val RATE_LIMIT_LIMIT: String = "X-RateLimit-Limit"

        /**
         * The number of remaining requests that can be made
         */
        public const val RATE_LIMIT_REMAINING: String = "X-RateLimit-Remaining"

        /**
         * Epoch time (seconds since 00:00:00 UTC on January 1, 1970) at which the rate limit resets
         */
        public const val RATE_LIMIT_RESET: String = "X-RateLimit-Reset"

        /**
         * Total time (in seconds) of when the current rate limit bucket will reset. Can have decimals to match previous millisecond ratelimit precision
         */
        public const val RATE_LIMIT_RESET_AFTER: String = "X-RateLimit-Reset-After"

        /**
         * A unique string denoting the rate limit being encountered (non-inclusive of top-level resources in the path)
         */
        public const val RATE_LIMIT_BUCKET: String = "X-RateLimit-Bucket"

        /**
         * Returned only on HTTP 429 responses if the rate limit encountered is the global rate limit (not per-route)
         */
        public const val RATE_LIMIT_GLOBAL: String = "X-RateLimit-Global"

        /**
         * Returned only on HTTP 429 responses.
         * Value can be `user` (per bot or user limit), `global` (per bot or user global limit), or `shared` (per resource limit)
         */
        public const val RATE_LIMIT_SCOPE: String = "X-RateLimit-Scope"

        /**
         * The `user` scope of [RATE_LIMIT_SCOPE].
         */
        public const val RATE_LIMIT_SCOPE_USER: String = "user"

        /**
         * The `global` scope of [RATE_LIMIT_SCOPE].
         */
        public const val RATE_LIMIT_SCOPE_GLOBAL: String = "global"

        /**
         * The `shared` scope of [RATE_LIMIT_SCOPE].
         */
        public const val RATE_LIMIT_SCOPE_SHARED: String = "shared"
    }
}


/**
 * [Rate Limit Response Structure](https://discord.com/developers/docs/topics/rate-limits#exceeding-a-rate-limit-rate-limit-response-structure)
 *
 * In the case that a rate limit is exceeded, the API will return an HTTP 429 response code with a JSON body.
 * Your application should rely on the `Retry-After` header or `retry_after` field to determine when to retry the request.
 *
 * @property message A message saying you are being rate limited.
 * @property retryAfter The number of seconds to wait before submitting another request.
 * @property global A value indicating if you are being globally rate limited or not
 * @property code An error code for some limits
 *
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
public class RateLimitResponse(
    public val message: String = "",
    @SerialName("retry_after")
    public val retryAfter: Double = 0.0,
    public val global: Boolean = false,
    public val code: Int? = null,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is RateLimitResponse) return false

        if (message != other.message) return false
        if (retryAfter.toBits() != other.retryAfter.toBits()) return false
        if (global != other.global) return false
        if (code != other.code) return false

        return true
    }

    override fun hashCode(): Int {
        var result = message.hashCode()
        result = 31 * result + retryAfter.hashCode()
        result = 31 * result + global.hashCode()
        result = 31 * result + (code?.hashCode() ?: 0)
        return result
    }

    override fun toString(): String =
        "RateLimitResponse(message=$message, retryAfter=$retryAfter, global=$global, code=$code)"
}

/**
 * The duration to wait before submitting another request.
 * @see RateLimitResponse.retryAfter
 */
public val RateLimitResponse.retryAfterDuration: Duration
    get() = retryAfter.seconds


/**
 * Cached rate-limit response headers for a request route.
 *
 * @property bucket The identifier of the rate limit bucket.
 * @property limit The maximum requests allowed in the bucket.
 * @property remaining The requests remaining in the bucket.
 * @property reset The epoch-second timestamp when the bucket resets.
 * @property resetAfter The seconds until the bucket resets.
 * @property global The global rate-limit response header value.
 * @property scope The rate-limit scope response header value.
 */
@OptIn(ExperimentalValueClassesApi::class)
@WillBecomeValue
@Serializable
internal class RateLimitData internal constructor(
    override val bucket: String,
    override val limit: Int,
    override val remaining: Int,
    override val reset: Int,
    override val resetAfter: Double,
    override val global: String,
    override val scope: String
) : RateLimit {
    override fun toString(): String {
        return "RateLimitData(" +
                "bucket='$bucket', " +
                "limit=$limit, " +
                "remaining=$remaining, " +
                "reset=$reset, " +
                "resetAfter=$resetAfter, " +
                "global='$global', " +
                "scope='$scope')"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is RateLimitData) return false

        if (limit != other.limit) return false
        if (remaining != other.remaining) return false
        if (reset != other.reset) return false
        if (resetAfter != other.resetAfter) return false
        if (bucket != other.bucket) return false
        if (global != other.global) return false
        if (scope != other.scope) return false

        return true
    }

    override fun hashCode(): Int {
        var result = limit
        result = 31 * result + remaining
        result = 31 * result + reset
        result = 31 * result + resetAfter.hashCode()
        result = 31 * result + bucket.hashCode()
        result = 31 * result + global.hashCode()
        result = 31 * result + scope.hashCode()
        return result
    }

}
