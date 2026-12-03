package org.company.app.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.company.app.data.remote.VideoPlatformApi
import org.company.app.domain.model.categories.VideoCategories
import org.company.app.domain.model.channel.Channel
import org.company.app.domain.model.comments.Comments
import org.company.app.domain.model.search.Search
import org.company.app.domain.model.videos.Youtube
import org.company.app.domain.repository.VideoService
import org.company.app.core.common.Layout
import org.company.app.core.common.LayoutInformation
import org.company.app.core.common.LayoutMeta
import org.company.app.core.common.LayoutType
import org.company.app.core.common.Meta
import org.company.app.core.common.UiData

class VideoServiceImpl(
    private val api: VideoPlatformApi,
) : VideoService {

    // The home layout used to be driven by a remote Firebase config. It is now a fixed local default
    // (list layout, favourites enabled) so the app has no third-party configuration dependency.
    private val defaultLayout = LayoutInformation(
        LayoutMeta(layoutType = LayoutType.List, favouriteEnabled = true)
    )

    fun fetchLayoutInformation(): Flow<LayoutInformation?> = flowOf(defaultLayout)

    fun fetchCanFavourite(): Flow<Boolean?> = flowOf(true)

    fun fetchSeverUi(): Flow<UiData?> = flowOf(
        UiData(
            layout = mapOf("layout_1" to Layout("list", null)),
            meta = Meta(canFavourite = true, mode = "layout_1")
        )
    )

    override suspend fun getVideoList(userRegion: String): Youtube {
        return api.getVideoList(userRegion)
    }

    override suspend fun getRelevance(): Youtube {
        return api.getRelevance()
    }

    override suspend fun getChannelDetail(channelId: String): Channel {
        return api.getChannelDetails(channelId)
    }

    override suspend fun getRelevanceVideos(): Youtube {
        return api.getRelevanceVideos()
    }

    override suspend fun getSearch(
        query: String,
        userRegion: String,
    ): Search {
        return api.getSearch(query, userRegion)
    }

    override suspend fun getChannelBranding(channelId: String): Channel {
        return api.getChannelBranding(channelId)
    }

    override suspend fun getPlaylists(channelId: String): Youtube {
        return api.getPlaylists(channelId)
    }

    override suspend fun getChannelSections(channelId: String): Youtube {
        return api.getChannelSections(channelId)
    }

    override suspend fun getChannelLiveStreams(channelID: String): Search {
        return api.getChannelLiveStreams(channelID)
    }

    override suspend fun getChannelVideos(playlistID: String): Youtube {
        return api.getChannelVideos(playlistID)
    }

    override suspend fun getOwnChannelVideos(channelId: String): Search {
        return api.getOwnChannelVideos(channelId)
    }

    override suspend fun getChannelCommunity(channelId: String): Youtube {
        return api.getChannelCommunity(channelId)
    }

    override suspend fun getComments(
        videoId: String,
        order: String,
    ): Comments {
        return api.getComments(videoId, order)
    }

    override suspend fun getVideoCategories(): VideoCategories {
        return api.getVideoCategories()
    }

    override suspend fun getSingleVideoDetail(videoId: String): Youtube {
        return api.getSingleVideoDetail(videoId)
    }

    override suspend fun getMultipleVideos(videoId: String): Youtube {
        return api.getMultipleVideos(videoId)
    }

    override suspend fun getChannelSearch(channelID: String, query: String): Search {
        return api.getChannelSearch(channelID, query)
    }

    override suspend fun getVideosUsingIds(ids: String): Youtube {
        return api.getVideosUsingIds(ids)
    }
}