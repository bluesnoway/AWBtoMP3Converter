package com.example.awbtomp3converter

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.awbtomp3converter.databinding.ActivityMainBinding
import com.guolindev.permissionx.PermissionX
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var selectedFileUri: Uri? = null
    private var convertedFile: File? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupPermissions()
        setupClickListeners()
    }
    
    private fun setupPermissions() {
        PermissionX.init(this)
            .permissions(
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.RECORD_AUDIO
            )
            .request { allGranted, _, _ ->
                if (!allGranted) {
                    Toast.makeText(
                        this,
                        "Please grant all permissions to use the app",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }
    
    private fun setupClickListeners() {
        binding.selectFileButton.setOnClickListener {
            selectAudioFile()
        }
        
        binding.convertButton.setOnClickListener {
            convertToMp3()
        }
        
        binding.shareButton.setOnClickListener {
            shareMp3File()
        }
    }
    
    private fun selectAudioFile() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "audio/*"
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        
        try {
            startActivityForResult(
                Intent.createChooser(intent, "Select an AWB file"),
                FILE_SELECT_CODE
            )
        } catch (ex: Exception) {
            Toast.makeText(this, "Please install a File Manager", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (requestCode == FILE_SELECT_CODE && resultCode == RESULT_OK) {
            data?.data?.let { uri ->
                selectedFileUri = uri
                val fileName = getFileName(uri)
                binding.selectedFileTextView.text = "Selected: $fileName"
                binding.convertButton.isEnabled = true
                binding.statusTextView.text = ""
                binding.shareButton.visibility = android.view.View.GONE
                convertedFile = null
            }
        }
    }
    
    private fun getFileName(uri: Uri): String {
        var result: String? = null
        if (uri.scheme == "content") {
            contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val displayNameIndex = cursor.getColumnIndex("_display_name")
                    if (displayNameIndex != -1) {
                        result = cursor.getString(displayNameIndex)
                    }
                }
            }
        }
        if (result == null) {
            result = uri.path?.substring(uri.path!!.lastIndexOf('/') + 1)
        }
        return result ?: "Unknown file"
    }
    
    private fun convertToMp3() {
        selectedFileUri?.let { uri ->
            CoroutineScope(Dispatchers.IO).launch {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = android.view.View.VISIBLE
                    binding.progressTextView.text = "Starting conversion..."
                    binding.convertButton.isEnabled = false
                }
                
                try {
                    // Get input file path
                    val inputPath = getRealPathFromUri(uri)
                    if (inputPath == null) {
                        withContext(Dispatchers.Main) {
                            binding.progressBar.visibility = android.view.View.GONE
                            binding.progressTextView.text = ""
                            binding.statusTextView.text = "Error: Cannot access file"
                            binding.convertButton.isEnabled = true
                        }
                        return@launch
                    }
                    
                    // Create output directory
                    val outputDir = File(
                        getExternalFilesDir(Environment.DIRECTORY_MUSIC),
                        "AWBtoMP3"
                    )
                    if (!outputDir.exists()) {
                        outputDir.mkdirs()
                    }
                    
                    // Generate output filename
                    val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                    val outputFileName = "converted_$timestamp.mp3"
                    val outputFile = File(outputDir, outputFileName)
                    
                    withContext(Dispatchers.Main) {
                        binding.progressTextView.text = "Converting AWB to MP3..."
                    }
                    
                    // Convert using FFmpeg
                    val command = arrayOf(
                        "-i", inputPath,
                        "-acodec", "libmp3lame",
                        "-ab", "192k",
                        "-ar", "44100",
                        "-ac", "2",
                        outputFile.absolutePath
                    )
                    
                    val result = FFmpegExecutor.execute(command)
                    
                    withContext(Dispatchers.Main) {
                        binding.progressBar.visibility = android.view.View.GONE
                        binding.progressTextView.text = ""
                        
                        if (result == 0 && outputFile.exists()) {
                            convertedFile = outputFile
                            binding.statusTextView.text = "Conversion successful!\nSaved to: ${outputFile.name}"
                            binding.shareButton.isEnabled = true
                            binding.shareButton.visibility = android.view.View.VISIBLE
                            Toast.makeText(
                                this@MainActivity,
                                "Conversion completed successfully",
                                Toast.LENGTH_LONG
                            ).show()
                        } else {
                            binding.statusTextView.text = "Conversion failed. Error code: $result"
                            binding.convertButton.isEnabled = true
                            Toast.makeText(
                                this@MainActivity,
                                "Conversion failed",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        binding.progressBar.visibility = android.view.View.GONE
                        binding.progressTextView.text = ""
                        binding.statusTextView.text = "Error: ${e.message}"
                        binding.convertButton.isEnabled = true
                        Toast.makeText(
                            this@MainActivity,
                            "Error during conversion: ${e.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
    }
    
    private fun getRealPathFromUri(uri: Uri): String? {
        return when (uri.scheme) {
            "content" -> {
                contentResolver.query(uri, arrayOf("_data"), null, null, null)?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        cursor.getString(0)
                    } else {
                        null
                    }
                }
            }
            "file" -> uri.path
            else -> null
        }
    }
    
    private fun shareMp3File() {
        convertedFile?.let { file ->
            if (file.exists()) {
                val fileUri = FileProvider.getUriForFile(
                    this,
                    "${packageName}.fileprovider",
                    file
                )
                
                val shareIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_STREAM, fileUri)
                    type = "audio/mpeg"
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                
                startActivity(Intent.createChooser(shareIntent, "Share MP3 File"))
            } else {
                Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    companion object {
        private const val FILE_SELECT_CODE = 1001
    }
}