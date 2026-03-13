package com.example.awbtomp3converter

import com.arthenica.mobileffmpeg.Config
import com.arthenica.mobileffmpeg.FFmpeg

object FFmpegExecutor {
    
    init {
        // Configure FFmpeg logging
        Config.enableLogCallback { log ->
            android.util.Log.d("FFmpeg", log.message)
        }
        
        Config.enableStatisticsCallback { statistics ->
            android.util.Log.d("FFmpeg", "Statistics: bitrate=${statistics.bitrate}, speed=${statistics.speed}")
        }
    }
    
    fun execute(command: Array<String>): Int {
        return FFmpeg.execute(command)
    }
    
    fun executeAsync(command: Array<String>, callback: (Int) -> Unit) {
        FFmpeg.executeAsync(command) { returnCode ->
            callback(returnCode)
        }
    }
    
    fun cancel() {
        FFmpeg.cancel()
    }
    
    fun getLastCommandOutput(): String {
        return Config.getLastCommandOutput()
    }
    
    fun getLastReturnCode(): Int {
        return Config.getLastReturnCode()
    }
}