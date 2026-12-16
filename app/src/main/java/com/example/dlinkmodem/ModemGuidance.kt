package com.example.dlinkmodem

/**
 * سطح راهنمایی برای نمایش با رنگ در رابط کاربری:
 * GOOD = سبز (بیشتر جای نگرانی نیست)
 * WARNING = زرد (نیاز به بررسی)
 * BAD = قرمز (تغییر تنظیم توصیه می‌شود)
 */
enum class GuidanceLevel {
    GOOD,
    WARNING,
    BAD
}

/**
 * یک خط راهنمایی برای نمایش در ModemInfoActivity.
 */
data class ModemGuidance(
    val label: String,          // مثلاً "کانال دाउن‌استریم"
    val value: String?,         // مقدار واقعی
    val level: GuidanceLevel,
    val advice: String          // توضیح کوتاه برای کاربر (مثلاً "این مقدار تیز است")
)
