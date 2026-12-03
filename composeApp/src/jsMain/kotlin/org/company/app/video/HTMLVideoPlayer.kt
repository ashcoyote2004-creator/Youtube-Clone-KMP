package org.company.app.video

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.browser.document
import org.company.app.html.HtmlView
import org.w3c.dom.HTMLElement

@Composable
fun HTMLVideoPlayer(
    videoId: String,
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
                video.setAttribute("src", "/media/$videoId")
                video.setAttribute("controls", "true")
                video.setAttribute("autoplay", "true")
                video.setAttribute("playsinline", "true")
                video.setAttribute("style", "width:100%;height:100%;background:#000")
                video
            },
            update = {
                it.setAttribute("width", "100%")
                it.setAttribute("height", "100%")
            }
        )
    }
}
private fun injectJavaScript(iframe: HTMLElement, script: String) {
    val scriptElement = document.createElement("script") as HTMLElement
    scriptElement.textContent = script
    iframe.appendChild(scriptElement)
}
