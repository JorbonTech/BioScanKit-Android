package com.bioscankit.android.analytics

data class AnalyticsConfiguration(
    val projectToken: String,
    val host: String,
    val appId: String,
    val appName: String,
    val environment: String,
    val debug: Boolean = false,
    val capturesAutomaticScreenViews: Boolean = false,
    val sessionReplayEnabled: Boolean = false,
    /**
     * Optional last chance to drop an event before it is sent, including events captured
     * automatically by the SDK. Returning true drops the event.
     */
    val shouldDropEvent: ((eventName: String, properties: Map<String, Any?>) -> Boolean)? = null,
) {
    companion object {
        fun postHogDefault(
            appId: String,
            appName: String,
            debug: Boolean = false,
            capturesAutomaticScreenViews: Boolean = false,
            sessionReplayEnabled: Boolean = false,
            shouldDropEvent: ((eventName: String, properties: Map<String, Any?>) -> Boolean)? = null,
        ) = AnalyticsConfiguration(
            projectToken = "phc_y4fqG9tbNmvjrbUvXRQuigkMuiaqWkFothJJM7MWFPAz",
            host = "https://us.i.posthog.com",
            appId = appId,
            appName = appName,
            environment = if (debug) "debug" else "app_store",
            debug = debug,
            capturesAutomaticScreenViews = capturesAutomaticScreenViews,
            sessionReplayEnabled = sessionReplayEnabled,
            shouldDropEvent = shouldDropEvent,
        )
    }
}
