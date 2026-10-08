package org.connecttag.lib.core.logging

public typealias DmdLogger = org.connecttag.lib.logging.DmdLogger

public object AppLog : org.connecttag.lib.logging.DmdLogger by org.connecttag.lib.logging.AppLog {
    public fun init(): Unit = org.connecttag.lib.logging.AppLog.init()
    public fun d(message: String): Unit = org.connecttag.lib.logging.AppLog.d(message)
    public fun i(message: String): Unit = org.connecttag.lib.logging.AppLog.i(message)
    public fun w(message: String): Unit = org.connecttag.lib.logging.AppLog.w(message)
    public fun e(message: String, throwable: Throwable? = null): Unit = org.connecttag.lib.logging.AppLog.e(message, throwable)
}
