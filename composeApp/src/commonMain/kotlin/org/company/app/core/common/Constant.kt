package org.company.app.core.common

object Constant {
    // Own backend (Cloudflare Worker). No YouTube API, no API key.
    const val API_PATH = "/api/v1/"
    const val FALLBACK_ORIGIN = "https://youtube-clone-kmp.example.workers.dev"
    const val TIMEOUT = 10000L
    // Videos are served from our own storage; the API returns the playable URL.
    const val VIDEO_URL = "/media/"
}
