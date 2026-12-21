package com.fnosari.bluetoothhid.utils

/** Talk stopwatch. Times are a monotonic clock in ms, passed in by the caller. */
data class PresentationTimer(val accumulatedMs: Long = 0, val startedAtMs: Long = STOPPED) {
    val running: Boolean get() = startedAtMs != STOPPED

    fun elapsedMs(nowMs: Long): Long = accumulatedMs + if (running) nowMs - startedAtMs else 0

    fun start(nowMs: Long): PresentationTimer = if (running) this else copy(startedAtMs = nowMs)

    fun pause(nowMs: Long): PresentationTimer =
        if (running) PresentationTimer(elapsedMs(nowMs)) else this

    companion object {
        const val STOPPED = -1L

        /** mm:ss, or h:mm:ss from one hour. */
        fun format(ms: Long): String {
            val s = ms / 1000
            val tail = "%02d:%02d".format(s / 60 % 60, s % 60)
            return if (s >= 3600) "${s / 3600}:$tail" else tail
        }
    }
}
