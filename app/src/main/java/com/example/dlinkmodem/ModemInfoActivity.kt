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

        val info: ModemInfo? = intent.getSerializableExtra("modem_info") as? ModemInfo
        if (info == null) {
            finish()
            return
        }

        val rows = listOf(
            GuidanceEngine.evaluateChannel(info.channel),
            GuidanceEngine.evaluateFrequency(info.frequency),
            GuidanceEngine.evaluateSnr(info.snr),
            GuidanceEngine.evaluatePower(info.power)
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
        tv.setPadding(0, 8, 0, 16)
        container.addView(tv)
    }
}
