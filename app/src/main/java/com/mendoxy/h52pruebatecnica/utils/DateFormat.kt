package com.mendoxy.h52pruebatecnica.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


fun Long.format(): String{
    val date = Date(this)
    val format = SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault())
    val formatted = format.format(date)
    return formatted
}