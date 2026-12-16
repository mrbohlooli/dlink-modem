package com.example.dlinkmodem

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        credentialManager = CredentialManager(this)

        val etUsername: EditText = findViewById(R.id.etUsername)
        val etPassword: EditText = findViewById(R.id.etPassword)
        val btnSave: Button = findViewById(R.id.btnSave)
        val btnLogin: Button = findViewById(R.id.btnLogin)

        // بارگذاری اعتبار ذخیره‌شده (اگر وجود داشته باشد)
        etUsername.setText(credentialManager.getSavedUsername() ?: "")
        etPassword.setText(credentialManager.getSavedPassword() ?: "")

        btnSave.setOnClickListener {
            credentialManager.saveCredentials(
                etUsername.text.toString(),
                etPassword.text.toString()
            )
            Toast.makeText(this, "اعتبار ذخیره شد", Toast.LENGTH_SHORT).show()
        }

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()
            if (username.isBlank() || password.isBlank()) {
                Toast.makeText(this, "لطفاً نام کاربری و رمز را وارد کنید", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // TODO: پیاده‌سازی واقعی ورود به مودم D-Link
            // مثال کلی (باید بر اساس مدل مودم اصلاح شود):
            /*
            val client = ModemClient("http://192.168.1.1")
            val response = client.login(username, password)
            if (response?.isSuccessful == true) {
                val page = client.getPage("/status.html") // مسیر صفحه وضعیت مودم
                val html = page?.body()?.string() ?: ""
                val intent = Intent(this, ModemInfoActivity::class.java).apply {
                    putExtra("html", html)
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "ورود ناموفق بود", Toast.LENGTH_SHORT).show()
            }
            */

            Toast.makeText(
                this,
                "برای فعال‌سازی واقعی scavenger مودم، لطفاً مدل مودم و ساختار HTML را به برنامه‌نویس بدهید.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
