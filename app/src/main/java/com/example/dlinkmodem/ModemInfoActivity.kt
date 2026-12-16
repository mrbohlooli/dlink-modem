package com.example.dlinkmodem

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class ModemInfoActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modem_info)

        container = findViewById(R.id.containerInfo)

        val html = intent.getStringExtra("html") ?: ""
        val info = ModemParser.parseInfo(html)

        // سطرهای نمونه (باید با ModemParser و مدل واقعی مودم پر شود)
        val rows = listOf(
            ModemGuidance("کانال", info.channel, GuidanceLevel.GOOD, getString(R.string.status_good)),
            ModemGuidance("فرکانس", info.frequency, GuidanceLevel.GOOD, getString(R.string.status_good)),
            ModemGuidance("SNR", info.snr, GuidanceLevel.WARNING, getString(R.string.status_warning)),
            ModemGuidance("قدرت", info.power, GuidanceLevel.BAD, getString(R.string.status_bad))
        )

        for (row in rows) {
            addRow(row)
        }
    }

    private fun addRow(row: ModemGuidance) {
        val tv = TextView(this)
        val color = when (row.level) {
            GuidanceLevel.GOOD -> R.color.statusGood
            GuidanceLevel.WARNING -> R.color.statusWarning
            GuidanceLevel.BAD -> R.color.statusBad
        }
        tv.setTextColor(ContextCompat.getColor(this, color))
        tv.text = "${row.label}: ${row.value ?: "نامشخص"}\n${row.advice}"
        tv.textSize = 16f
        container.addView(tv)
    }
}
