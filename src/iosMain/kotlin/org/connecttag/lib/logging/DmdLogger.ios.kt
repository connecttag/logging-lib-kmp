package org.connecttag.lib.logging

import platform.Foundation.NSLog

public class IosLogger : DmdLogger {
    override fun d(tag: String, message: String) {
        NSLog("[$tag] [DEBUG] $message")
    }

    override fun i(tag: String, message: String) {
        NSLog("[$tag] [INFO] $message")
    }

    override fun w(tag: String, message: String) {
        NSLog("[$tag] [WARN] $message")
    }

    override fun e(tag: String, message: String, throwable: Throwable?) {
        val details = throwable?.stackTraceToString()?.let { "\n$it" } ?: ""
        NSLog("[$tag] [ERROR] $message$details")
    }
}

public actual fun getLogger(): DmdLogger = IosLogger()

public actual fun initializeLogging() {
    // iOS NSLog needs no explicit initialization
}
