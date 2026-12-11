package com.nuvio.app.core.ui

import androidx.compose.runtime.staticCompositionLocalOf

/**
 * True while the app is drawn on the Android Auto car screen (parked use).
 * Car screens are short (about 480 dp tall) and touched at arm's length, so a few
 * screens use smaller banners and larger player controls there.
 */
val LocalCarScreen = staticCompositionLocalOf { false }
