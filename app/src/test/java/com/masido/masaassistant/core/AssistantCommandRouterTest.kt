package com.masido.masaassistant.core

import org.junit.Assert.assertEquals
import org.junit.Test

class AssistantCommandRouterTest {
    @Test
    fun routesArabicSettingsCommand() {
        assertEquals(AssistantCommand.OPEN_SETTINGS, AssistantCommandRouter.route("افتح الإعدادات"))
    }

    @Test
    fun doesNotPretendDeviceStatusIsImplemented() {
        assertEquals(
            AssistantCommand.DEVICE_STATUS_NOT_AVAILABLE,
            AssistantCommandRouter.route("حالة الجهاز")
        )
    }

    @Test
    fun unknownInputRemainsUnknown() {
        assertEquals(AssistantCommand.UNKNOWN, AssistantCommandRouter.route("شغل الموسيقى"))
    }
}
