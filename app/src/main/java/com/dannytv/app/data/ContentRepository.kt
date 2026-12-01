package com.dannytv.app.data

import com.dannytv.app.core.Config
import com.dannytv.app.core.Mode
import com.dannytv.app.core.Net
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

object ContentRepository {
    private val _content = MutableStateFlow(Content())
    val content = _content.asStateFlow()

    suspend fun refresh(cfg: Config) {
        _content.value = Content(loading = true)
        _content.value = try {
            val all = withContext(Dispatchers.IO) {
                when (cfg.mode) {
                    Mode.M3U -> M3UParser.parse(Net.get(cfg.m3uUrl))
                    Mode.XTREAM -> XtreamClient(cfg.baseUrl, cfg.user, cfg.pass).run {
                        live() + vod() + series()
                    }
                }
            }
            Content(
                live = all.filter { it.kind == Kind.LIVE },
                movies = all.filter { it.kind == Kind.MOVIE },
                series = all.filter { it.kind == Kind.SERIES }
            )
        } catch (e: Exception) {
            Content(error = e.message ?: "Error de carga")
        }
    }
}
