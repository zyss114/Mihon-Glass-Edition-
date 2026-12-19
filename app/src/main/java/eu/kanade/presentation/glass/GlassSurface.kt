package eu.kanade.presentation.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
    val shape = remember(radius) {
        RoundedCornerShape(radius)
    }

    val glassBrush = remember(dark) {
        if (dark) {
            Brush.verticalGradient(
                colorStops = arrayOf(
                    0.00f to Color.White.copy(alpha = 0.22f),
                    0.18f to Color(0xFF454B58).copy(alpha = 0.88f),
                    0.55f to Color(0xFF303640).copy(alpha = 0.92f),
                    1.00f to Color(0xFF20242C).copy(alpha = 0.94f),
                ),
            )
        } else {
            Brush.verticalGradient(
                colorStops = arrayOf(
                    0.00f to Color.White.copy(alpha = 0.95f),
                    0.20f to Color(0xFFF4F7FC).copy(alpha = 0.92f),
                    0.60f to Color(0xFFEFF3FA).copy(alpha = 0.92f),
                    1.00f to Color(0xFFE0E7F2).copy(alpha = 0.94f),
                ),
            )
        }
    }

    val borderBrush = remember(dark) {
        if (dark) {
            Brush.verticalGradient(
                colorStops = arrayOf(
                    0.00f to Color.White.copy(alpha = 0.48f),
                    0.35f to Color.White.copy(alpha = 0.18f),
                    0.75f to Color.White.copy(alpha = 0.08f),
                    1.00f to Color.White.copy(alpha = 0.20f),
                ),
            )
        } else {
            Brush.verticalGradient(
                colorStops = arrayOf(
                    0.00f to Color.White.copy(alpha = 1.00f),
                    0.35f to Color.White.copy(alpha = 0.85f),
                    0.75f to Color(0xFFB8C5D8).copy(alpha = 0.45f),
                    1.00f to Color.White.copy(alpha = 0.70f),
                ),
            )
        }
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(brush = glassBrush)
            .border(
                width = GlassTokens.borderWidth,
                brush = borderBrush,
                shape = shape,
            ),
        content = content,
    )
} 
