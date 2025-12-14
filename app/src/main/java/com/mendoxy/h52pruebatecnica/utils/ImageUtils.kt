package com.mendoxy.h52pruebatecnica.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import java.io.ByteArrayOutputStream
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

fun fileToBase64(path: String): String?{
    val file = File(path)
    if(!file.exists()) return null

    // Reducir el tamaño antes de convertir para mayor velocidad
    val bitmap = BitmapFactory.decodeFile(file.path)
    val outputStream = ByteArrayOutputStream()
    // Calidad al 50%
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream)
    val bytes = outputStream.toByteArray()
    return Base64.encodeToString(bytes, Base64.NO_WRAP)
}