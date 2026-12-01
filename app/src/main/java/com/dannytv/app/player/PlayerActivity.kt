package com.dannytv.app.player

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.MediaItem
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.dannytv.app.core.Const
import com.dannytv.app.ui.theme.Bg
import com.dannytv.app.ui.theme.DannyTvTheme
import com.dannytv.app.ui.theme.Primary

class PlayerActivity : ComponentActivity() {

    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        val url = intent.getStringExtra(Const.EXTRA_URL)
        val title = intent.getStringExtra(Const.EXTRA_TITLE).orEmpty()
        if (url.isNullOrBlank()) { finish(); return }

        val http = DefaultHttpDataSource.Factory()
            .setUserAgent(Const.UA)
            .setAllowCrossProtocolRedirects(true)

        val p = ExoPlayer.Builder(this)
            .setMediaSourceFactory(DefaultMediaSourceFactory(DefaultDataSource.Factory(this, http)))
            .build()
            .apply {
                setMediaItem(MediaItem.fromUri(url))
                prepare()
                playWhenReady = true
            }
        player = p

        setContent {
            DannyTvTheme {
                var controls by remember { mutableStateOf(true) }
                var mode by remember { mutableIntStateOf(AspectRatioFrameLayout.RESIZE_MODE_FIT) }

                Box(Modifier.fillMaxSize().background(Color.Black)) {
                    AndroidView(
                        factory = { ctx ->
                            PlayerView(ctx).apply {
                                this.player = p
                                useController = false
                                resizeMode = mode
                            }
                        },
                        update = { it.resizeMode = mode },
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(Unit) { detectTapGestures { controls = !controls } }
                    )

                    AnimatedVisibility(controls) {
                        Column(Modifier.fillMaxSize()) {
                            Row(
                                Modifier.fillMaxWidth().background(Bg.copy(alpha = 0.72f)).padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton({ finish() }) {
                                    Icon(Icons.Rounded.ArrowBack, null, tint = Primary)
                                }
                                Text(title, color = Color.White)
                                Spacer(Modifier.weight(1f))
                                IconButton({
                                    mode = if (mode == AspectRatioFrameLayout.RESIZE_MODE_FIT)
                                        AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                                    else AspectRatioFrameLayout.RESIZE_MODE_FIT
                                }) {
                                    Icon(Icons.Rounded.Fullscreen, null, tint = Primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        player?.release()
        player = null
        super.onDestroy()
    }
}
