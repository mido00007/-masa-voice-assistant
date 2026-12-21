package com.masido.masaassistant.core

import org.junit.Assert.assertEquals
import org.junit.Test

class AssistantIntentParserTest {
    @Test
    fun recognizesEnglishSettingsCommand() {
        assertEquals(AssistantIntent.OPEN_SETTINGS, AssistantIntentParser.parse("  Open Settings "))
    }

    @Test
    fun recognizesArabicSettingsCommand() {
        assertEquals(AssistantIntent.OPEN_SETTINGS, AssistantIntentParser.parse("افتح الإعدادات"))
    }

    @Test
    fun recognizesDeviceStatusInBothLanguages() {
        assertEquals(AssistantIntent.CHECK_DEVICE_STATUS, AssistantIntentParser.parse("device status"))
        assertEquals(AssistantIntent.CHECK_DEVICE_STATUS, AssistantIntentParser.parse("حالة الجهاز"))
    }

    @Test
    fun rejectsUnknownAndEmptyInput() {
        assertEquals(AssistantIntent.UNKNOWN, AssistantIntentParser.parse(""))
        assertEquals(AssistantIntent.UNKNOWN, AssistantIntentParser.parse("delete everything"))
        assertEquals(AssistantIntent.UNKNOWN, AssistantIntentParser.parse("نفذ أي شيء"))
    }
}
