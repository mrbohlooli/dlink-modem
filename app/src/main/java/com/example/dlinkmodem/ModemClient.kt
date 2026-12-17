package com.example.dlinkmodem

import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

/**
 * کلاینت HTTP برای ارتباط با صفحات وب مودم D-Link.
 * تمام آدرس‌ها و مسیرها از ModemSettings می‌آیند تا برای هر مدل قابل تغییر باشد.
 */
class ModemClient(private val settings: ModemSettings) {

    private val client = OkHttpClient()

    fun login(username: String, password: String): Response? {
        val formBody = FormBody.Builder()
            .add(settings.usernameField, username)
            .add(settings.passwordField, password)
            .build()

        val request = Request.Builder()
            .url("${settings.baseUrl}${settings.loginPath}")
            .post(formBody)
            .build()

        return client.newCall(request).execute()
    }

    fun getStatusPage(): Response? {
        val request = Request.Builder()
            .url("${settings.baseUrl}${settings.statusPath}")
            .get()
            .build()
        return client.newCall(request).execute()
    }
}
