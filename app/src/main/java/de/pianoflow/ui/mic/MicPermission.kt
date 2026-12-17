package de.pianoflow.ui.mic

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.core.content.ContextCompat

/** Mikrofon-Berechtigung: prüfen und, falls sie dauerhaft abgelehnt wurde, die App-Einstellungen öffnen. */
object MicPermission {
    fun granted(ctx: Context): Boolean =
        ContextCompat.checkSelfPermission(ctx, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED

    /** Öffnet die Android-Einstellungen von PianoFlow (dort unter „Berechtigungen“ → „Mikrofon“ erlauben). */
    fun openSettings(ctx: Context) {
        ctx.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", ctx.packageName, null)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
}
