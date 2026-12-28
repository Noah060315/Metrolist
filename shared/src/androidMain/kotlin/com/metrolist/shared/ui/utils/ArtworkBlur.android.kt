package com.metrolist.shared.ui.utils

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

actual fun Modifier.artworkBlur(
    radius: Dp,
    backgroundColor: Color,
): Modifier {
    if (radius <= 0.dp) return this
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        graphicsLayer {
            val radiusPx = radius.toPx()
            if (radiusPx >= 0.5f) {
                renderEffect =
                    RenderEffect
                        .createBlurEffect(radiusPx, radiusPx, Shader.TileMode.MIRROR)
                        .asComposeRenderEffect()
            }
            clip = true
        }
    } else {
        blur(radius)
    }
}
