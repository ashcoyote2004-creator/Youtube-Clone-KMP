package org.company.app.video

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.company.app.html.HtmlView
import org.w3c.dom.HTMLElement

/** Plays a video from your own storage/CDN with the browser's native HTML5 player. */
@Composable
fun HTMLVideoPlayer(
    videoUrl: String,
    modifier: Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HtmlView(
            modifier = modifier.fillMaxWidth(),
            factory = {
                val video = createElement("video") as HTMLElement
                video.setAttribute("src", videoUrl)
                video.setAttribute("controls", "true")
                video.setAttribute("playsinline", "true")
                video.setAttribute("width", "100%")
                video.setAttribute("height", "100%")
                video
            },
            update = {
                it.setAttribute("width", "100%")
                it.setAttribute("height", "100%")
            }
        )
    }
}
