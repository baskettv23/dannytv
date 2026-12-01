package com.dannytv.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dannytv.app.core.Config
import com.dannytv.app.data.ContentRepository
import com.dannytv.app.data.Stream
import com.dannytv.app.ui.components.DannyBottomBar
import com.dannytv.app.ui.components.DannyTopBar
import com.dannytv.app.ui.theme.Bg

@Composable
fun AppShell(cfg: Config, onPlay: (Stream) -> Unit) {
    val content by ContentRepository.content.collectAsStateWithLifecycle()
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }

    LaunchedEffect(cfg) { ContentRepository.refresh(cfg) }

    Scaffold(bottomBar = { DannyBottomBar(tab) { tab = it } }, containerColor = Bg) { pad ->
        Column(Modifier.padding(pad).background(Bg)) {
            DannyTopBar(query) { query = it }
            when (tab) {
                0 -> HomeScreen(content, query, onPlay)
                1 -> StreamGridScreen(content.live, query, "Sin canales", onPlay)
                2 -> StreamGridScreen(
                    content.live.filter { it.group?.contains("deport", true) == true },
                    query, "Sin deportes", onPlay
                )
                3 -> StreamGridScreen(content.movies, query, "Sin películas", onPlay)
                else -> StreamGridScreen(content.series, query, "Sin series", onPlay)
            }
        }
    }
}
