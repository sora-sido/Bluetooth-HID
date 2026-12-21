package com.fnosari.bluetoothhid.connectivity.hid.layouts

import com.fnosari.bluetoothhid.connectivity.hid.HIDKeys

/**
 * Japanese JIS (Windows / Linux). `\`, `_` and `|` sit on the JIS-only keys
 * (usages 0x87 / 0x89), which HIDDescriptor (max 0x65) cannot send, so they are
 * reported as untypeable. The host IME must be in direct (alphanumeric) input.
 */
object JisLayout : TableKeyboardLayout("jis") {
    init {
        for (c in 'a'..'z') pair(HIDKeys.letter(c), c, c.uppercaseChar())
        val shiftedDigits = "!\"#$%&'()"
        for (d in 1..9) pair(HIDKeys.digit(d), '0' + d, shiftedDigits[d - 1])
        key('0', HIDKeys.digit(0))
        pair(HIDKeys.MINUS, '-', '=')
        pair(HIDKeys.EQUAL, '^', '~')
        pair(HIDKeys.LEFT_BRACKET, '@', '`')
        pair(HIDKeys.RIGHT_BRACKET, '[', '{')
        pair(HIDKeys.BACKSLASH, ']', '}')
        pair(HIDKeys.SEMICOLON, ';', '+')
        pair(HIDKeys.QUOTE, ':', '*')
        pair(HIDKeys.COMMA, ',', '<')
        pair(HIDKeys.PERIOD, '.', '>')
        pair(HIDKeys.SLASH, '/', '?')
    }
}
