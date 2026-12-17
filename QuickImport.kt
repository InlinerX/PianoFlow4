package de.pianoflow.ui.files

import android.content.ClipboardManager
import android.content.Context
import android.net.Uri
import android.widget.EditText
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.ViewCompat
import de.pianoflow.data.MyFiles

private fun save(c: Context, uris: List<Uri>) {
    val n = uris.count { MyFiles.add(c, it, "") != null }
    Toast.makeText(c, if (n > 0) "$n gespeichert" else "Nichts zum Speichern gefunden", Toast.LENGTH_SHORT).show()
}

@Composable
fun FilesWithImport(onBack: () -> Unit, onOpenSong: (String) -> Unit) {
    val c = LocalContext.current
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { if (it.isNotEmpty()) save(c, it) }
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.weight(1f)) { FilesScreen(onBack, onOpenSong) }
        Column(Modifier.navigationBarsPadding().padding(horizontal = 12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { pick.launch(arrayOf("*/*")) }) { Text("📂 Von überall") }
                OutlinedButton(onClick = {
                    val clip = (c.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).primaryClip
                    save(c, (0 until (clip?.itemCount ?: 0)).mapNotNull { clip?.getItemAt(it)?.uri })
                }) { Text("📋 Zwischenablage") }
            }
            // Nimmt Bilder an, die die Handy-Tastatur (Zwischenablage unten) einfügt.
            AndroidView(modifier = Modifier.fillMaxWidth(), factory = { ctx ->
                EditText(ctx).apply {
                    hint = "Hier tippen und Bild aus der Tastatur einfügen"
                    setHintTextColor(android.graphics.Color.GRAY)
                    ViewCompat.setOnReceiveContentListener(this, arrayOf("image/*")) { _, payload ->
                        val clip = payload.clip
                        val uris = (0 until clip.itemCount).mapNotNull { clip.getItemAt(it).uri }
                        if (uris.isEmpty()) payload else { save(ctx, uris); null }
                    }
                }
            })
        }
    }
}
