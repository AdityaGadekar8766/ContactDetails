package com.example.contactdetails

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var contactList: ArrayList<Contact>
    private lateinit var adapter: ContactAdapter

    // Launchers
    private val addContactLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val name = result.data!!.getStringExtra("name") ?: ""
                val email = result.data!!.getStringExtra("email") ?: ""
                val phone = result.data!!.getStringExtra("phone") ?: ""

                contactList.add(Contact(name, email, phone))
                adapter.notifyItemInserted(contactList.size - 1)
            }
        }

    private val editContactLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val name = result.data!!.getStringExtra("name") ?: ""
                val email = result.data!!.getStringExtra("email") ?: ""
                val phone = result.data!!.getStringExtra("phone") ?: ""
                val position = result.data!!.getIntExtra("position", -1)

                if (position != -1) {
                    contactList[position].name = name
                    contactList[position].email = email
                    contactList[position].phone = phone
                    adapter.notifyItemChanged(position)
                }
            }
        }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewContacts)
        fabAdd = findViewById(R.id.fabAdd)

        contactList = ArrayList()
        adapter = ContactAdapter(this, contactList, editContactLauncher)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter


        fabAdd.setOnClickListener {
            val intent = Intent(this, AddContactActivity::class.java)
            addContactLauncher.launch(intent)
        }




    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK && data != null) {
            val name = data.getStringExtra("name") ?: ""
            val email = data.getStringExtra("email") ?: ""
            val phone = data.getStringExtra("phone") ?: ""

            when (requestCode) {
                1 -> { // Add Contact
                    val newContact = Contact(name, email, phone)
                    contactList.add(newContact)
                    adapter.notifyItemInserted(contactList.size - 1)
                }
                2 -> { // Edit Contact
                    val position = data.getIntExtra("position", -1)
                    if (position != -1) {
                        val updatedContact = Contact(name, email, phone)
                        contactList[position] = updatedContact
                        adapter.notifyItemChanged(position)
                    }
                }
            }
        }
    }


}
