package com.metrolist.shared.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf

val LocalNativeWindowBlurActive = compositionLocalOf { false }

@Composable
expect fun ApplyNativeDialogWindowBlur(enabled: Boolean = true)
