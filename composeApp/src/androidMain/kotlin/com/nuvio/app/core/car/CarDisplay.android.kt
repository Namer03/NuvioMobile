package com.nuvio.app.core.car

import android.app.Activity
import android.os.Build
import android.view.Display

/**
 * Marks the activity Android Auto starts on the car screen (the full build's
 * CarLauncherActivity, listed with the CAR_LAUNCHER category).
 */
interface CarDisplayHost

/**
 * True while this activity is shown on the Android Auto car screen. When the
 * phone disconnects, Android moves the activity back to the phone's display and
 * this turns false again.
 */
fun Activity.isOnCarDisplay(): Boolean {
    if (this !is CarDisplayHost) return false
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R) return true
    val displayId = display?.displayId ?: return true
    return displayId != Display.DEFAULT_DISPLAY
}
