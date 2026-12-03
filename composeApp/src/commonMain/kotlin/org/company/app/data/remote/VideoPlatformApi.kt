package org.company.app.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.company.app.core.common.AppConfig
import org.company.app.domain.model.categories.VideoCategories
import org.company.app.domain.model.channel.Channel
import org.company.app.domain.model.comments.Comments
import org.company.app.domain.model.search.Search
import org.company.app.domain.model.videos.Youtube

/**
 * Client for the platform's own REST API (see docs/BACKEND_API.md for the contract).
 *
 * When no backend is configured ([AppConfig.isBackendConfigured] is false) every call returns an
 * empty result without touching the network, so the UI shows its "no videos yet" state instead of
 * fake content.
 */
class VideoPlatformApi(
    private val client: HttpClient
) {
    private suspend inline fun <reified T> fetch(
        empty: T,
        path: String,
        crossinline params: io.ktor.client.request.HttpRequestBuilder.() -> Unit = {},
    ): T {
        if (!AppConfig.isBackendConfigured) return empty
        return client.get("${AppConfig.apiBaseUrl}/v1/$path") { params() }.body()
    }

    suspend fun getVideoList(userRegion: String): Youtube =
        fetch(Youtube(items = emptyList()), "videos") { parameter("region", userRegion) }

    suspend fun getRelevance(): Youtube =
        fetch(Youtube(items = emptyList()), "videos/recommended")

    suspend fun getRelevanceVideos(): Youtube =
        fetch(Youtube(items = emptyList()), "videos/latest")

    suspend fun getVideosUsingIds(ids: String): Youtube =
        fetch(Youtube(items = emptyList()), "videos") { parameter("ids", ids) }

    suspend fun getSingleVideoDetail(videoId: String): Youtube =
        fetch(Youtube(items = emptyList()), "videos") { parameter("ids", videoId) }

    suspend fun getMultipleVideos(videoId: String): Youtube =
        fetch(Youtube(items = emptyList()), "videos") { parameter("ids", videoId) }

    suspend fun getChannelDetails(channelId: String): Channel =
        fetch(Channel(items = emptyList()), "channels/$channelId")

    suspend fun getChannelBranding(channelId: String): Channel =
        fetch(Channel(items = emptyList()), "channels/$channelId/branding")

    suspend fun getSearch(query: String, userRegion: String): Search =
        fetch(Search(items = emptyList()), "search") {
            parameter("q", query)
            parameter("region", userRegion)
        }

    suspend fun getPlaylists(channelId: String): Youtube =
        fetch(Youtube(items = emptyList()), "channels/$channelId/playlists")

    suspend fun getChannelSections(channelId: String): Youtube =
        fetch(Youtube(items = emptyList()), "channels/$channelId/sections")

    suspend fun getChannelLiveStreams(channelID: String): Search =
        fetch(Search(items = emptyList()), "channels/$channelID/live")

    suspend fun getChannelVideos(playlistID: String): Youtube =
        fetch(Youtube(items = emptyList()), "playlists/$playlistID/videos")

    suspend fun getOwnChannelVideos(channelId: String): Search =
        fetch(Search(items = emptyList()), "channels/$channelId/videos")

    suspend fun getChannelCommunity(channelId: String): Youtube =
        fetch(Youtube(items = emptyList()), "channels/$channelId/community")

    suspend fun getComments(videoId: String, order: String): Comments =
        fetch(Comments(items = emptyList()), "videos/$videoId/comments") { parameter("order", order) }

    suspend fun getVideoCategories(): VideoCategories =
        fetch(VideoCategories(items = emptyList()), "categories")

    suspend fun getChannelSearch(channelID: String, query: String): Search =
        fetch(Search(items = emptyList()), "channels/$channelID/search") { parameter("q", query) }
}
