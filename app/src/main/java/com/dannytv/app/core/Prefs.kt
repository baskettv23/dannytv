package com.dannytv.app.core

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

enum class Mode { M3U, XTREAM }

data class Config(
    val mode: Mode = Mode.M3U,
    val m3uUrl: String = "",
    val baseUrl: String = "",
    val user: String = "",
    val pass: String = ""
) {
    val configured: Boolean
        get() = if (mode == Mode.M3U) m3uUrl.isNotBlank() else baseUrl.isNotBlank() && user.isNotBlank()
}

private val Context.store by preferencesDataStore(Const.PREFS)

class Prefs(private val ctx: Context) {
    private object K {
        val MODE = stringPreferencesKey("mode")
        val M3U = stringPreferencesKey("m3u")
        val BASE = stringPreferencesKey("base")
        val USER = stringPreferencesKey("user")
        val PASS = stringPreferencesKey("pass")
    }

    val config: Flow<Config> = ctx.store.data.map { p ->
        Config(
            mode = if (p[K.MODE] == "xtream") Mode.XTREAM else Mode.M3U,
            m3uUrl = p[K.M3U].orEmpty(),
            baseUrl = p[K.BASE].orEmpty(),
            user = p[K.USER].orEmpty(),
            pass = p[K.PASS].orEmpty()
        )
    }

    suspend fun save(c: Config) {
        ctx.store.edit { p ->
            p[K.MODE] = if (c.mode == Mode.XTREAM) "xtream" else "m3u"
            p[K.M3U] = c.m3uUrl.trim()
            p[K.BASE] = c.baseUrl.trim().trimEnd('/')
            p[K.USER] = c.user.trim()
            p[K.PASS] = c.pass
        }
    }
}
