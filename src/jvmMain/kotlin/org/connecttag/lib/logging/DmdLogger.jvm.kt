package org.connecttag.lib.logging

import org.slf4j.LoggerFactory

public class DesktopLogger : DmdLogger {
    override fun d(tag: String, message: String) {
        LoggerFactory.getLogger(tag).debug(message)
    }

    override fun i(tag: String, message: String) {
        LoggerFactory.getLogger(tag).info(message)
    }

    override fun w(tag: String, message: String) {
        LoggerFactory.getLogger(tag).warn(message)
    }

    override fun e(tag: String, message: String, throwable: Throwable?) {
        if (throwable != null) {
            LoggerFactory.getLogger(tag).error(message, throwable)
        } else {
            LoggerFactory.getLogger(tag).error(message)
        }
    }
}

public actual fun getLogger(): DmdLogger = DesktopLogger()

public actual fun initializeLogging() {
    // SLF4J initializes automatically via classpath binding
}
