package com.example.contactdetails

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddContactActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etContact: EditText
    private lateinit var btnSave: Button

    private var contactPosition: Int = -1  // for edit mode

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etContact = findViewById(R.id.etContact)
        btnSave = findViewById(R.id.btnSave)

        // Check if editing an existing contact
        val intent = intent
        if (intent.hasExtra("name")) {
            etName.setText(intent.getStringExtra("name"))
            etEmail.setText(intent.getStringExtra("email"))
            etContact.setText(intent.getStringExtra("phone"))
            contactPosition = intent.getIntExtra("position", -1)
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val phone = etContact.text.toString().trim()

            val resultIntent = Intent().apply {
                putExtra("name", name)
                putExtra("email", email)
                putExtra("phone", phone)
                putExtra("position", contactPosition)
            }

            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}
