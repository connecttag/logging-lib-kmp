package org.connecttag.lib.logging

public interface DmdLogger {
    public fun d(tag: String, message: String)
    public fun i(tag: String, message: String)
    public fun w(tag: String, message: String)
    public fun e(tag: String, message: String, throwable: Throwable? = null)
}

public expect fun getLogger(): DmdLogger

public expect fun initializeLogging()

public object AppLog : DmdLogger {
    private val logger: DmdLogger by lazy { getLogger() }

    public fun init(): Unit = initializeLogging()

    override fun d(tag: String, message: String): Unit = logger.d(tag, message)
    override fun i(tag: String, message: String): Unit = logger.i(tag, message)
    override fun w(tag: String, message: String): Unit = logger.w(tag, message)
    override fun e(tag: String, message: String, throwable: Throwable?): Unit = logger.e(tag, message, throwable)

    // Convenience overloads with default tag
    public fun d(message: String): Unit = d("AppLog", message)
    public fun i(message: String): Unit = i("AppLog", message)
    public fun w(message: String): Unit = w("AppLog", message)
    public fun e(message: String, throwable: Throwable? = null): Unit = e("AppLog", message, throwable)
}
