package com.example.dlinkmodem

import org.jsoup.Jsoup
import org.jsoup.nodes.Document

/**
 * نتیجه پارس کردن صفحه وضعیت مودم.
 */
data class ModemInfo(
    val channel: String? = null,        // کانال (مثلاً Downstream/Upstream)
    val frequency: String? = null,      // فرکانس
    val snr: String? = null,            // نسبت سیگنال به نویز
    val power: String? = null,          // قدرت سیگنال
    val rawHtml: String? = null
)

/**
 * پارس می‌کند خروجی HTML صفحه مودم.
 * نکته: انتخابگرها (selectors) باید بسته به مدل مودم D-Link اصلاح شوند.
 */
object ModemParser {

    fun parseInfo(html: String): ModemInfo {
        val doc: Document = Jsoup.parse(html)

        // مثال‌های استخراج (باید باHTML واقعی مودم تطبیق داده شود):
        // val channel = doc.select("td.channel").first()?.text()
        // val frequency = doc.select("td.frequency").first()?.text()
        // val snr = doc.select("td.snr").first()?.text()
        // val power = doc.select("td.power").first()?.text()

        return ModemInfo(
            channel = null, // جایگزین با مقدار واقعی
            frequency = null,
            snr = null,
            power = null,
            rawHtml = html
        )
    }
}
