package com.fnosari.bluetoothhid.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PresentationTimerTest {

    @Test
    fun startsStopped() {
        val t = PresentationTimer()
        assertFalse(t.running)
        assertEquals(0L, t.elapsedMs(5_000))
    }

    @Test
    fun countsWhileRunning() {
        val t = PresentationTimer().start(1_000)
        assertTrue(t.running)
        assertEquals(4_000L, t.elapsedMs(5_000))
    }

    @Test
    fun pauseKeepsElapsedAndResumeAccumulates() {
        val paused = PresentationTimer().start(0).pause(3_000)
        assertEquals(3_000L, paused.elapsedMs(60_000))
        assertEquals(5_000L, paused.start(60_000).elapsedMs(62_000))
    }

    @Test
    fun repeatedStartAndPauseAreNoOps() {
        val t = PresentationTimer().start(0)
        assertEquals(t, t.start(2_000))
        val p = t.pause(3_000)
        assertEquals(p, p.pause(9_000))
    }

    @Test
    fun formats() {
        assertEquals("00:00", PresentationTimer.format(999))
        assertEquals("01:05", PresentationTimer.format(65_000))
        assertEquals("1:00:01", PresentationTimer.format(3_601_000))
    }
}
