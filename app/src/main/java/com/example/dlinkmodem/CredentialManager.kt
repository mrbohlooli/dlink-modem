package com.example.dlinkmodem

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

/**
 * ذخیره امن نام کاربری و رمز عبور مودم با استفاده از EncryptedSharedPreferences.
 * مقادیر در ذخیره امن اندروید (Keystore) رمزگذاری می‌شوند.
 */
class CredentialManager(private val context: Context) {

    private val prefs by lazy {
        val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
        EncryptedSharedPreferences.create(
            "dlink_modem_prefs",
            masterKeyAlias,
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun saveCredentials(username: String, password: String) {
        prefs.edit()
            .putString("username", username)
            .putString("password", password)
            .apply()
    }

    fun getSavedUsername(): String? = prefs.getString("username", null)
    fun getSavedPassword(): String? = prefs.getString("password", null)

    fun clearCredentials() {
        prefs.edit().clear().apply()
    }
}
