package com.dannytv.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dannytv.app.data.Stream
import com.dannytv.app.ui.theme.*

@Composable
fun NeonLogo(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Rounded.PlayArrow, null, tint = Primary, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(4.dp))
        Text(
            "DannyTV",
            style = MaterialTheme.typography.titleLarge,
            color = Primary,
            modifier = Modifier.neonGlow(Primary, 8.dp, 0.7f)
        )
    }
}

@Composable
fun NeonFilledButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(
        modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Primary)
            .neonGlow(Primary, 14.dp, 1.2f)
            .clickable { onClick() }
            .padding(horizontal = 22.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Rounded.PlayArrow, null, tint = OnPrimary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, color = OnPrimary, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun NeonOutlineButton(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector?, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(
        modifier
            .clip(RoundedCornerShape(14.dp))
            .border(1.dp, Primary.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(icon, null, tint = Primary, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(text, color = Primary, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun DannyTopBar(query: String, onQuery: (String) -> Unit) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.Menu, null, tint = Primary, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(10.dp))
            NeonLogo(Modifier.weight(1f))
            Icon(Icons.Rounded.Cast, null, tint = Primary, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(12.dp))
            Icon(Icons.Rounded.FileDownload, null, tint = Primary, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(12.dp))
            Box(
                Modifier.size(24.dp).clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Primary, Secondary)))
            )
            Spacer(Modifier.width(12.dp))
            Icon(Icons.Rounded.Settings, null, tint = Primary, modifier = Modifier.size(19.dp))
        }
        Spacer(Modifier.height(10.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceHigh)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.Search, null, tint = Primary, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            SearchField(query, onQuery)
        }
    }
}

@Composable
private fun SearchField(value: String, onValue: (String) -> Unit) {
    androidx.compose.foundation.text.BasicTextField(
        value = value,
        onValueChange = onValue,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = TextPrimary),
        modifier = Modifier.fillMaxWidth(),
        decorationBox = { inner ->
            if (value.isEmpty()) {
                Text("Buscar título o actor…", color = TextMuted, style = MaterialTheme.typography.bodyMedium)
            }
            inner()
        }
    )
}

@Composable
fun DannyBottomBar(selected: Int, onSelect: (Int) -> Unit) {
    NavigationBar(containerColor = Color.Black, tonalElevation = 0.dp) {
        val items = listOf(
            Icons.Rounded.Home to "Inicio",
            Icons.Rounded.LiveTv to "En vivo",
            Icons.Rounded.SportsSoccer to "Deportes",
            Icons.Rounded.Movie to "Películas",
            Icons.Rounded.VideoLibrary to "Series"
        )
        items.forEachIndexed { i, (icon, label) ->
            NavigationBarItem(
                selected = selected == i,
                onClick = { onSelect(i) },
                icon = { Icon(icon, label, modifier = Modifier.size(21.dp)) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Primary,
                    selectedTextColor = Primary,
                    unselectedIconColor = TextMuted,
                    unselectedTextColor = TextMuted,
                    indicatorColor = SurfaceHigh
                )
            )
        }
    }
}

@Composable
fun ChannelCard(s: Stream, onClick: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    Column(
        Modifier
            .width(118.dp)
            .onFocusChanged { focused = it.isFocused }
            .focusable()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface)
            .then(if (focused) Modifier.neonGlow(Primary, 12.dp, 1.5f) else Modifier)
            .clickable { onClick() }
            .padding(6.dp)
    ) {
        AsyncImage(
            model = s.logo,
            contentDescription = s.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(Color.Black)
        )
        Spacer(Modifier.height(6.dp))
        Text(
            s.name,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = if (focused) Primary else TextPrimary,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            s.group ?: "",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = TextMuted,
            style = MaterialTheme.typography.labelSmall
        )
    }
}
