package com.dannytv.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dannytv.app.core.Const
import com.dannytv.app.core.Prefs
import com.dannytv.app.data.Stream
import com.dannytv.app.player.PlayerActivity
import com.dannytv.app.ui.screens.AppShell
import com.dannytv.app.ui.screens.LoginScreen
import com.dannytv.app.ui.theme.Bg
import com.dannytv.app.ui.theme.DannyTvTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = Prefs(applicationContext)

        setContent {
            DannyTvTheme {
                val cfg by prefs.config.collectAsStateWithLifecycle(initialValue = null)
                val c = cfg
                Box(Modifier.fillMaxSize().background(Bg)) {
                    when {
                        c == null -> Unit
                        !c.configured -> LoginScreen(prefs)
                        else -> AppShell(c) { play(it) }
                    }
                }
            }
        }
    }

    private fun play(s: Stream) {
        startActivity(
            Intent(this, PlayerActivity::class.java).apply {
                putExtra(Const.EXTRA_URL, s.url)
                putExtra(Const.EXTRA_TITLE, s.name)
            }
        )
    }
}
