package com.example.dlinkmodem

import java.io.Serializable

/**
 * نتیجه پارس کردن صفحه وضعیت مودم.
 */
data class ModemInfo(
    val channel: String? = null,
    val frequency: String? = null,
    val snr: String? = null,
    val power: String? = null,
    val rawHtml: String? = null
) : Serializable
