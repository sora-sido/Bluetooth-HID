package com.fnosari.bluetoothhid.connectivity.hid.layouts

import com.fnosari.bluetoothhid.connectivity.hid.HIDKeys
import com.fnosari.bluetoothhid.connectivity.hid.HIDModifiers.L_SHIFT
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class JisLayoutTest {

    private fun assertKey(c: Char, usage: Int, mods: Int = 0) =
        assertEquals("'$c'", listOf(KeyStroke(usage, mods)), JisLayout.strokesFor(c))

    @Test
    fun idAndRegistration() {
        assertEquals("jis", JisLayout.id)
        assertEquals(JisLayout, Layouts.byId("jis"))
    }

    /** `\ | _` live on the JIS-only keys 0x87/0x89, above HIDDescriptor's 0x65 limit. */
    @Test
    fun printableAsciiExceptJisOnlyKeys() {
        val missing = (32..126).map { it.toChar() }.filter { JisLayout.strokesFor(it) == null }
        assertEquals(listOf('\\', '_', '|'), missing)
    }

    @Test
    fun usagesStayInsideDescriptorRange() {
        (32..126).mapNotNull { JisLayout.strokesFor(it.toChar()) }.flatten()
            .forEach { assert(it.usage <= HIDKeys.MENU) }
        assertNull(JisLayout.strokesFor('¥'))
    }

    @Test
    fun knownPositions() {
        assertKey('a', HIDKeys.letter('a'))
        assertKey('"', HIDKeys.digit(2), L_SHIFT)
        assertKey('(', HIDKeys.digit(8), L_SHIFT)
        assertKey('=', HIDKeys.MINUS, L_SHIFT)
        assertKey('^', HIDKeys.EQUAL)
        assertKey('@', HIDKeys.LEFT_BRACKET)
        assertKey('[', HIDKeys.RIGHT_BRACKET)
        assertKey(']', HIDKeys.BACKSLASH)
        assertKey('+', HIDKeys.SEMICOLON, L_SHIFT)
        assertKey(':', HIDKeys.QUOTE)
        assertKey('*', HIDKeys.QUOTE, L_SHIFT)
    }
}
