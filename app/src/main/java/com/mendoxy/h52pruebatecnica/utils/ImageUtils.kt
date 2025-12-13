package com.mendoxy.h52pruebatecnica.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

fun compressImageFile(context: Context, originalFile: File): File {
    val bitmap = BitmapFactory.decodeFile(originalFile.path)
    val newFile = File(context.cacheDir, "compressed_${originalFile.name}")
    val stream = FileOutputStream(newFile)
    // Comprime al 50% de calidad, formato JPEG
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, stream)
    stream.flush()
    stream.close()
    return newFile
}