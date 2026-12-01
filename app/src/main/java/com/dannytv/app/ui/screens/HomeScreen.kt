package com.dannytv.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dannytv.app.data.Content
import com.dannytv.app.data.Stream
import com.dannytv.app.ui.components.ChannelCard
import com.dannytv.app.ui.components.NeonFilledButton
import com.dannytv.app.ui.components.NeonOutlineButton
import com.dannytv.app.ui.theme.*

@Composable
fun HomeScreen(content: Content, query: String, onPlay: (Stream) -> Unit) {
    val hero = content.movies.firstOrNull() ?: content.live.firstOrNull()

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 28.dp)) {
        item { if (hero != null) Hero(hero, onPlay) }
        item { SectionHeader("En vivo") }
        item { RowOf(content.live, query, onPlay) }
        item { SectionHeader("Películas") }
        item { RowOf(content.movies, query, onPlay) }
        item { SectionHeader("Series") }
        item { RowOf(content.series, query, onPlay) }
        if (content.loading) item {
            Row(Modifier.fillMaxWidth().padding(20.dp), horizontalArrangement = Arrangement.Center) {
                CircularProgressIndicator(color = Primary, strokeWidth = 2.dp, modifier = Modifier.size(26.dp))
            }
        }
        content.error?.let {
            item { Text(it, color = Danger, modifier = Modifier.padding(16.dp)) }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleLarge,
        color = TextPrimary,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 8.dp)
    )
}

@Composable
private fun RowOf(list: List<Stream>, query: String, onPlay: (Stream) -> Unit) {
    val filtered = if (query.isBlank()) list.take(20) else list.filter { it.name.contains(query, true) }.take(20)
    LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(filtered, key = { it.id + it.url }) { ChannelCard(it) { onPlay(it) } }
    }
}

@Composable
private fun Hero(s: Stream, onPlay: (Stream) -> Unit) {
    Column(Modifier.fillMaxWidth()) {
        Box(Modifier.fillMaxWidth().height(190.dp)) {
            AsyncImage(
                model = s.logo,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Transparent, Bg))
                )
            )
        }
        Column(Modifier.padding(horizontal = 16.dp)) {
            Text("RECOMENDACIÓN GENERAL", color = Primary, style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(6.dp))
            Text(
                s.name.uppercase(),
                style = MaterialTheme.typography.displayLarge,
                color = Primary,
                modifier = Modifier.neonGlow(Primary, 6.dp, 1.4f)
            )
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("★", color = Gold)
                Spacer(Modifier.width(6.dp))
                Text(s.group ?: "En directo", color = TextMuted, style = MaterialTheme.typography.labelSmall)
            }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                NeonFilledButton("Reproducir") { onPlay(s) }
                NeonOutlineButton("Ver ficha", null) { onPlay(s) }
            }
            Spacer(Modifier.height(6.dp))
        }
    }
}
