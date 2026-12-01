package com.dannytv.app.ui.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.neonGlow(color: Color, corner: Dp = 22.dp, intensity: Float = 1f): Modifier =
    drawBehind {
        val r = corner.toPx()
        drawRoundRect(
            brush = Brush.radialGradient(
                colors = listOf(color.copy(alpha = 0.20f * intensity), Color.Transparent),
                center = center,
                radius = size.maxDimension * 0.72f
            ),
            cornerRadius = CornerRadius(r)
        )
        for (i in 1..6) {
            val w = i * 2.2.dp.toPx()
            val a = 0.055f * intensity * (7 - i) / 6f
            drawRoundRect(color = color.copy(alpha = a), cornerRadius = CornerRadius(r), style = Stroke(w))
        }
    }
