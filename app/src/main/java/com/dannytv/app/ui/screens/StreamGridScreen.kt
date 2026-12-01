package com.dannytv.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dannytv.app.data.Stream
import com.dannytv.app.ui.components.ChannelCard
import com.dannytv.app.ui.theme.TextMuted

@Composable
fun StreamGridScreen(list: List<Stream>, query: String, empty: String, onPlay: (Stream) -> Unit) {
    val filtered = if (query.isBlank()) list else list.filter { it.name.contains(query, true) }

    if (filtered.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(empty, color = TextMuted)
        }
        return
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(filtered, key = { it.id + it.url }) { s ->
            ChannelCard(s) { onPlay(s) }
        }
    }
}
