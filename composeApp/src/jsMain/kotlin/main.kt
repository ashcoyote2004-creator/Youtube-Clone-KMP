import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.window
import org.company.app.App
import org.company.app.core.common.AppConfig
import org.jetbrains.skiko.wasm.onWasmReady

/** Reads the public runtime config written to `config.js` at deploy time (no secrets). */
private fun loadRuntimeConfig() {
    val cfg = window.asDynamic().APP_CONFIG
    if (cfg != null && cfg != undefined) {
        AppConfig.apiBaseUrl = (cfg.apiBaseUrl as? String).orEmpty()
    }
    AppConfig.siteUrl = window.location.origin
}

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    loadRuntimeConfig()

    if (js("navigator.serviceWorker")) {
        js("navigator.serviceWorker.register('/service-worker.js')")
            .then { console.log("Service Worker Registered") }
            .catch { console.log("Service Worker Registration Failed") }
    }

    onWasmReady {
        ComposeViewport(viewportContainerId = "ComposeTarget") {
            App()
        }
    }
}
