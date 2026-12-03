package org.company.app.core.common

object Constant {
    const val TIMEOUT = 10000L
}

/**
 * Runtime configuration for the platform's own backend.
 *
 * [apiBaseUrl] is the root of YOUR video-platform API (for example `https://api.example.com`).
 * It is empty until a backend is connected, in which case the app makes no network calls for
 * content and shows an "no videos uploaded yet" empty state. On the web build it is read from
 * `config.js` (written at deploy time from the `API_BASE_URL` environment variable); no secrets
 * ever belong here — only a public URL.
 */
object AppConfig {
    var apiBaseUrl: String = ""
        set(value) {
            field = value.trim().trimEnd('/')
        }

    /** Public origin of the site, used to build shareable links. */
    var siteUrl: String = ""
        set(value) {
            field = value.trim().trimEnd('/')
        }

    val isBackendConfigured: Boolean get() = apiBaseUrl.isNotBlank()

    fun watchUrl(videoId: String?): String = "$siteUrl/watch?v=${videoId.orEmpty()}"
    fun channelUrl(channelId: String?): String = "$siteUrl/channel/${channelId.orEmpty()}"
}
