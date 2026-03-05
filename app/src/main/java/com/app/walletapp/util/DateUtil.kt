package com.app.walletapp.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//Clase que posee una función para formatear la fecha en el adapter y hacerla legible en la vista
object DateUtil {
    fun formatTimestamp(timestamp: Long): String {
        val simpleDataFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return simpleDataFormat.format(Date(timestamp))
    }
}