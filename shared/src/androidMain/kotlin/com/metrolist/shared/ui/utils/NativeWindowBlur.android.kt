package com.metrolist.shared.ui.utils

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.graphics.drawable.toDrawable
import com.metrolist.shared.settings.Settings
import java.util.function.Consumer
import android.graphics.Color as AndroidColor

private tailrec fun Context.findActivityOrNull(): Activity? =
    when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivityOrNull()
        else -> null
    }

@Composable
fun rememberCrossWindowBlurSupported(): Boolean {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false
    val context = LocalContext.current
    val windowManager = remember(context) { context.getSystemService(WindowManager::class.java) }
    var supported by remember(windowManager) { mutableStateOf(windowManager?.isCrossWindowBlurEnabled == true) }
    DisposableEffect(windowManager, context) {
        if (windowManager == null) return@DisposableEffect onDispose {}
        val listener = Consumer<Boolean> { enabled -> supported = enabled }
        windowManager.addCrossWindowBlurEnabledListener(context.mainExecutor, listener)
        supported = windowManager.isCrossWindowBlurEnabled
        onDispose {
            windowManager.removeCrossWindowBlurEnabledListener(listener)
        }
    }
    return supported
}

@Composable
fun ApplyActivityWindowBlur(
    enabled: Boolean,
    radiusDp: Float,
    fallbackBackgroundColor: Color,
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val supported = rememberCrossWindowBlurSupported()
    val activity = remember(context) { context.findActivityOrNull() }
    val active = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && enabled && supported && radiusDp >= 1f
    val radiusPx = with(density) { radiusDp.coerceIn(0f, 80f).dp.roundToPx() }
    DisposableEffect(activity, active, radiusPx, fallbackBackgroundColor) {
        val target = activity ?: return@DisposableEffect onDispose {}
        val window = target.window
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && active) {
            target.setTranslucent(true)
            window.setBackgroundDrawable(AndroidColor.TRANSPARENT.toDrawable())
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply { blurBehindRadius = radiusPx }
            window.setBackgroundBlurRadius(radiusPx)
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                window.setBackgroundBlurRadius(0)
                window.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
                window.attributes = window.attributes.apply { blurBehindRadius = 0 }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                target.setTranslucent(false)
            }
            window.setBackgroundDrawable(fallbackBackgroundColor.toArgb().toDrawable())
        }
        onDispose {}
    }
}

@Composable
actual fun ApplyNativeDialogWindowBlur(enabled: Boolean) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return
    val blurActive = LocalNativeWindowBlurActive.current
    val radiusDp = Settings.shared.nativeWindowBlurRadius
    val density = LocalDensity.current
    val view = LocalView.current
    val radiusPx = with(density) { radiusDp.coerceIn(0f, 80f).dp.roundToPx() }
    SideEffect {
        val window = (view.parent as? DialogWindowProvider)?.window ?: return@SideEffect
        if (enabled && blurActive && radiusPx > 0) {
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply { blurBehindRadius = radiusPx }
            window.setBackgroundBlurRadius(radiusPx)
        } else {
            window.setBackgroundBlurRadius(0)
            window.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply { blurBehindRadius = 0 }
        }
    }
}
