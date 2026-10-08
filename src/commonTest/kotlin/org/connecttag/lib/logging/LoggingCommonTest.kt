package org.connecttag.lib.logging

import kotlin.test.Test
import kotlin.test.assertNotNull

class LoggingCommonTest {
    @Test
    fun testAppLogDelegation() {
        AppLog.init()
        AppLog.d("TestTag", "Debug message")
        AppLog.i("TestTag", "Info message")
        AppLog.w("TestTag", "Warn message")
        AppLog.e("TestTag", "Error message", RuntimeException("Sample exception"))

        AppLog.d("Convenience debug message")
        AppLog.i("Convenience info message")
        AppLog.w("Convenience warn message")
        AppLog.e("Convenience error message")
        assertNotNull(AppLog)
    }
}
