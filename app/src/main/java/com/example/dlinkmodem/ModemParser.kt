package com.example.dlinkmodem

import org.jsoup.Jsoup
import org.jsoup.nodes.Document

object ModemParser {

    fun parseInfo(html: String, settings: ModemSettings): ModemInfo {
        val doc: Document = Jsoup.parse(html)

        val channel = doc.select(settings.selectorChannel).first()?.text()?.ifBlank { null }
        val frequency = doc.select(settings.selectorFrequency).first()?.text()?.ifBlank { null }
        val snr = doc.select(settings.selectorSnr).first()?.text()?.ifBlank { null }
        val power = doc.select(settings.selectorPower).first()?.text()?.ifBlank { null }

        return ModemInfo(
            channel = channel,
            frequency = frequency,
            snr = snr,
            power = power,
            rawHtml = html
        )
    }
}
