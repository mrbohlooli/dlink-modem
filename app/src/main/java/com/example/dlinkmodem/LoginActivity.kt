package com.example.dlinkmodem

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var credentialManager: CredentialManager
    private lateinit var settings: ModemSettings
    private val scope = CoroutineScope(Dispatchers.Main)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        credentialManager = CredentialManager(this)
        settings = ModemSettings.fromPreferences(this)

        val etUsername: EditText = findViewById(R.id.etUsername)
        val etPassword: EditText = findViewById(R.id.etPassword)
        val btnSave: Button = findViewById(R.id.btnSave)
        val btnLogin: Button = findViewById(R.id.btnLogin)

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
                Toast.makeText(this, getString(R.string.enter_credentials), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            scope.launch {
                try {
                    val client = ModemClient(settings)
                    val response = client.login(username, password)

                    if (response?.isSuccessful != true) {
                        scope.launch {
                            Toast.makeText(this@LoginActivity, getString(R.string.login_failed), Toast.LENGTH_SHORT).show()
                        }
                        return@launch
                    }

                    val statusResponse = client.getStatusPage()
                    val html = statusResponse?.body()?.string() ?: ""
                    if (html.isBlank()) {
                        scope.launch {
                            Toast.makeText(this@LoginActivity, getString(R.string.fetch_failed), Toast.LENGTH_SHORT).show()
                        }
                        return@launch
                    }

                    val info = ModemParser.parseInfo(html, settings)

                    val intent = Intent(this@LoginActivity, ModemInfoActivity::class.java).apply {
                        putExtra("modem_info", info)
                        putExtra("settings", settings)
                    }
                    startActivity(intent)

                } catch (e: Exception) {
                    scope.launch {
                        Toast.makeText(this@LoginActivity, "خطا: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }
}
