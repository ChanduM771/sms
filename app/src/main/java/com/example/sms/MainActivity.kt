package com.example.sms

import android.Manifest
import android.content.pm.PackageManager
import android.os.*
import android.telephony.SmsManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private val smsPermissionCode = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.SEND_SMS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.SEND_SMS),
                smsPermissionCode
            )
        }

        val phoneET = findViewById<EditText>(R.id.editTextPhone)
        val msgET = findViewById<EditText>(R.id.editTextMessage)
        val sendBtn = findViewById<Button>(R.id.buttonSend)

        sendBtn.setOnClickListener {
            val phone = phoneET.text.toString()
            val message = msgET.text.toString()

            if (phone.isNotEmpty() && message.isNotEmpty()) {
                sendSMS(phone, message)
            } else {
                Toast.makeText(this, "Please enter phone and message", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun sendSMS(
        phoneNumber: String,
        message: String
    ) {
        try {
            val smsManager: SmsManager = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                this.getSystemService(SmsManager::class.java)
            } else {
                @Suppress("DEPRECATION")
                SmsManager.getDefault()
            }

            smsManager.sendTextMessage(
                phoneNumber,
                null,
                message,
                null,
                null
            )

            Toast.makeText(
                this,
                "SMS Sent",
                Toast.LENGTH_SHORT
            ).show()

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "SMS Failed: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
