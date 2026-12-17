package com.example.dlinkmodem

import android.content.Context
import android.content.SharedPreferences
import androidx.preference.PreferenceManager

/**
 * تنظیمات قابل تغییر برای هر مدل مودم D-Link.
 * تمام مقادیر از SharedPreferences می‌آیند و کاربر می‌تواند آن‌ها را در Settings عوض کند.
 */
data class ModemSettings(
    val baseUrl: String,
    val loginPath: String,
    val statusPath: String,
    val usernameField: String,
    val passwordField: String,
    val selectorChannel: String,
    val selectorFrequency: String,
    val selectorSnr: String,
    val selectorPower: String
) {

    companion object {
        fun fromPreferences(context: Context): ModemSettings {
            val prefs: SharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)
            return ModemSettings(
                baseUrl = prefs.getString("modem_ip", "http://192.168.1.1")?.trimEnd { '/' } ?: "http://192.168.1.1",
                loginPath = prefs.getString("login_path", "/login.html") ?: "/login.html",
                statusPath = prefs.getString("status_path", "/status.html") ?: "/status.html",
                usernameField = prefs.getString("username_field", "username") ?: "username",
                passwordField = prefs.getString("password_field", "password") ?: "password",
                selectorChannel = prefs.getString("selector_channel", "td.channel") ?: "td.channel",
                selectorFrequency = prefs.getString("selector_frequency", "td.frequency") ?: "td.frequency",
                selectorSnr = prefs.getString("selector_snr", "td.snr") ?: "td.snr",
                selectorPower = prefs.getString("selector_power", "td.power") ?: "td.power"
            )
        }
    }
}
