package com.example.dlinkmodem

import okhttp3.FormBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

/**
 * کلاینت ساده برای ارسال درخواست به صفحات وب مودم D-Link.
 * NOTE: این کلاس یک شروع است؛ باید بر اساس مدل مودم تنظیم شود
 * (مثال: کوکی، سشن، فرم‌های لاگین و مسیر صفحات).
 */
class ModemClient(private val baseUrl: String) {

    private val client = OkHttpClient()

    fun login(username: String, password: String): Response? {
        val formBody = FormBody.Builder()
            .add("username", username)   // نام فیلد‌ها ممکن است متفاوت باشد
            .add("password", password)
            .build()

        val request = Request.Builder()
            .url("$baseUrl/login")        // مسیر لاگین مودم (مثلاً http://192.168.1.1/login)
            .post(formBody)
            .build()

        return client.newCall(request).execute()
    }

    fun getPage(path: String): Response? {
        val request = Request.Builder()
            .url("$baseUrl$path")         // مسیر اطلاعات مودم (مثلاً /status.html یا /wan.html)
            .get()
            .build()
        return client.newCall(request).execute()
    }
}
