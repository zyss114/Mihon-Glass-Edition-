package eu.kanade.presentation.glass

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object GlassTokens {
    val corner = 24.dp
    val borderWidth = 1.dp
    val smallCorner = 16.dp
    val largeCorner = 32.dp
}

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    dark: Boolean = true,
    radius: Dp = GlassTokens.corner,
    content: @Composable BoxScope.() -> Unit,
) {
    val shape = RoundedCornerShape(radius)

    val top = if (dark) {
        Color.White.copy(alpha = 0.16f)
    } else {
        Color.White.copy(alpha = 0.78f)
    }

    val bottom = if (dark) {
        Color(0xFF20242C).copy(alpha = 0.88f)
    } else {
        Color(0xFFE8EDF5).copy(alpha = 0.90f)
    }

    val edge = if (dark) {
        Color.White.copy(alpha = 0.22f)
    } else {
        Color.White.copy(alpha = 0.85f)
    }

    val animatedTop by animateColorAsState(
        targetValue = top,
        animationSpec = tween(durationMillis = 250),
        label = "GlassTop",
    )

    val animatedBottom by animateColorAsState(
        targetValue = bottom,
        animationSpec = tween(durationMillis = 250),
        label = "GlassBottom",
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(animatedTop, animatedBottom),
                ),
            )
            .border(
                width = GlassTokens.borderWidth,
                color = edge,
                shape = shape,
            ),
        content = content,
    )
}
