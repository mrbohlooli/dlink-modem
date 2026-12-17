package com.example.dlinkmodem

/**
 * سطح راهنمایی برای نمایش با رنگ در رابط کاربری.
 */
enum class GuidanceLevel {
    GOOD,    // سبز
    WARNING, // زرد
    BAD      // قرمز
}

/**
 * یک خط راهنمایی برای نمایش در ModemInfoActivity.
 */
data class ModemGuidance(
    val label: String,
    val value: String?,
    val level: GuidanceLevel,
    val advice: String
)

/**
 * محاسبه سطح راهنمایی بر اساس مقدار استخراج شده.
 *-commerce هر مدل مودم مقادیر متفاوتی دارد، این مثالی مبنی بر مقادیر رایج DSL است.
 */
object GuidanceEngine {

    fun evaluateSnr(snr: String?): ModemGuidance {
        val value = snr ?: return ModemGuidance("SNR", null, GuidanceLevel.WARNING, "مقدار SNR یافت نشد")
        val num = value.removeSurroundingWhitespace().replace(Regex("[^0-9.]"), "").toDoubleOrNull()
        val level = when {
            num == null -> GuidanceLevel.WARNING
            num >= 20.0 -> GuidanceLevel.GOOD
            num >= 10.0 -> GuidanceLevel.WARNING
            else -> GuidanceLevel.BAD
        }
        val advice = when (level) {
            GuidanceLevel.GOOD -> "نسبت سیگنال به نویز مناسب است"
            GuidanceLevel.WARNING -> "SNR در مرز قابل قبول است"
            GuidanceLevel.BAD -> "SNR پایین است، کیفیت خط را بررسی کنید"
        }
        return ModemGuidance("SNR", snr, level, advice)
    }

    fun evaluatePower(power: String?): ModemGuidance {
        val value = power ?: return ModemGuidance("قدرت", null, GuidanceLevel.WARNING, "مقدار قدرت یافت نشد")
        val num = value.removeSurroundingWhitespace().replace(Regex("[^0-9.-]"), "").toDoubleOrNull()
        val level = when {
            num == null -> GuidanceLevel.WARNING
            num in -7.0..7.0 -> GuidanceLevel.GOOD
            num in -10.0..10.0 -> GuidanceLevel.WARNING
            else -> GuidanceLevel.BAD
        }
        val advice = when (level) {
            GuidanceLevel.GOOD -> "قدرت سیگنال در 범ت خوب است"
            GuidanceLevel.WARNING -> "قدرت سیگنال به مرزی نزدیک است"
            GuidanceLevel.BAD -> "قدرت سیگنال بسیار بالا یا پایین است، تنظیمات را بررسی کنید"
        }
        return ModemGuidance("قدرت سیگنال", power, level, advice)
    }

    fun evaluateChannel(channel: String?): ModemGuidance {
        return ModemGuidance("کانال", channel, GuidanceLevel.GOOD, "канал شناسایی شد")
    }

    fun evaluateFrequency(frequency: String?): ModemGuidance {
        return ModemGuidance("فرکانس", frequency, GuidanceLevel.GOOD, "فرکانس شناسایی شد")
    }
}
