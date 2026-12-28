package com.metrolist.shared.ui.utils

import android.view.Gravity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import com.metrolist.shared.ui.LocalIsTv
import com.metrolist.shared.ui.theme.LocalOneUiDesign

@Composable
actual fun ApplyOneUiDialogGravity() {
    val oneUi = LocalOneUiDesign.current
    val isTv = LocalIsTv.current
    if (!oneUi || isTv) return
    val view = LocalView.current
    val bottomMarginPx = with(LocalDensity.current) { 16.dp.roundToPx() }
    SideEffect {
        val window = (view.parent as? DialogWindowProvider)?.window ?: return@SideEffect
        window.setGravity(Gravity.BOTTOM)
        window.attributes = window.attributes.apply { y = bottomMarginPx }
    }
}
