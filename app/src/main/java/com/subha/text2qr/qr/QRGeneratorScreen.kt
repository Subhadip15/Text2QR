package com.subha.text2qr.qr

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.subha.text2qr.utils.FileUtils
import com.subha.text2qr.utils.QRUtils

@Composable
fun QRGeneratorScreen() {
    var text by remember { mutableStateOf("") }
    val context = LocalContext.current
    val bitmap = remember(text) { if (text.isNotEmpty()) QRUtils.generateQRCode(text) else null }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter text or URL") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(32.dp))

        Box(modifier = Modifier.size(250.dp).padding(8.dp), contentAlignment = Alignment.Center) {
            bitmap?.let {
                Image(bitmap = it.asImageBitmap(), contentDescription = "QR Code", modifier = Modifier.fillMaxSize())
            } ?: Text("Enter text to preview", color = MaterialTheme.colorScheme.outline)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { bitmap?.let { FileUtils.saveToGallery(context, it) } },
                enabled = bitmap != null,
                modifier = Modifier.weight(1f)
            ) { Text("Save") }

            OutlinedButton(
                onClick = { bitmap?.let { FileUtils.shareQR(context, it) } },
                enabled = bitmap != null,
                modifier = Modifier.weight(1f)
            ) { Text("Share") }
        }
    }
}