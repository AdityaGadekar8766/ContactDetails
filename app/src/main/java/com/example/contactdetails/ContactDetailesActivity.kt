package com.example.contactdetails

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContactDetailsActivity : AppCompatActivity() {

    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailContact: TextView
    private lateinit var tvDetailEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_details)

        tvDetailName = findViewById(R.id.tvDetailName)
        tvDetailContact = findViewById(R.id.tvDetailContact)
        tvDetailEmail = findViewById(R.id.tvDetailEmail)



        val name = intent.getStringExtra("name")
        val email = intent.getStringExtra("email")
        val phone = intent.getStringExtra("phone")

        Log.d("ContactDetails", "Received: $name, $email, $phone")

        tvDetailName.text = name
        tvDetailContact.text = phone
        tvDetailEmail.text = email
    }
}
