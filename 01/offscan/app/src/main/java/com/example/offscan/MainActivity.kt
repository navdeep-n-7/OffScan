package com.example.offscan

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.mlkit.vision.documentscanner.GmsDocumentScanner
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult

class MainActivity : AppCompatActivity() {

    private lateinit var scanner: GmsDocumentScanner
    private var tempScannedPdfUri: Uri? = null

    // 1. File picker launcher: lets you choose path & edit filename
    private val saveFileLauncher = registerForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { destinationUri ->
        if (destinationUri != null && tempScannedPdfUri != null) {
            savePdfToChosenLocation(tempScannedPdfUri!!, destinationUri)
        }
    }

    // 2. ML Kit Document Scanner launcher
    private val scannerLauncher: ActivityResultLauncher<IntentSenderRequest> =
        registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val scanResult = GmsDocumentScanningResult.fromActivityResultIntent(result.data)
                val pdfUri = scanResult?.pdf?.uri

                if (pdfUri != null) {
                    tempScannedPdfUri = pdfUri
                    // Opens the file picker with a prefilled editable name
                    val defaultFileName = "Scan_${System.currentTimeMillis()}.pdf"
                    saveFileLauncher.launch(defaultFileName)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 3. Scanner configuration
        val options = GmsDocumentScannerOptions.Builder()
            .setScannerMode(GmsDocumentScannerOptions.SCANNER_MODE_FULL)
            .setPageLimit(100)
            .setResultFormats(GmsDocumentScannerOptions.RESULT_FORMAT_PDF)
            .build()

        scanner = GmsDocumentScanning.getClient(options)

        // 4. UI Trigger Button
        val scanButton = Button(this).apply {
            text = "Scan Notes 📸"
            textSize = 20f
            setOnClickListener {
                scanner.getStartScanIntent(this@MainActivity)
                    .addOnSuccessListener { intentSender ->
                        scannerLauncher.launch(IntentSenderRequest.Builder(intentSender).build())
                    }
                    .addOnFailureListener { error ->
                        Toast.makeText(this@MainActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }
        setContentView(scanButton)
    }

    // 5. Streams the scanned PDF directly into your chosen file path
    private fun savePdfToChosenLocation(sourceUri: Uri, targetUri: Uri) {
        try {
            contentResolver.openInputStream(sourceUri)?.use { input ->
                contentResolver.openOutputStream(targetUri)?.use { output ->
                    input.copyTo(output)
                }
            }
            Toast.makeText(this, "File successfully saved! 🎉", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(this, "Failed to save: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}