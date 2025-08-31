package com.example.contactdetails

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.recyclerview.widget.RecyclerView

class ContactAdapter(
    private val context: Context,
    private val contactList: ArrayList<Contact>,
    private val editContactLauncher: ActivityResultLauncher<Intent>
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvContact: TextView = itemView.findViewById(R.id.tvContact)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contactList[position]
        holder.tvName.text = contact.name
        holder.tvContact.text = contact.phone

        // Click → open details
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ContactDetailsActivity::class.java).apply {
                putExtra("name", contact.name)
                putExtra("email", contact.email)
                putExtra("phone", contact.phone)
            }
            context.startActivity(intent)
        }

        // Delete button
        holder.btnDelete.setOnClickListener {
            val builder = androidx.appcompat.app.AlertDialog.Builder(context)
            builder.setTitle("Delete Contact")
            builder.setMessage("Are you sure you want to delete ${contact.name}?")

            builder.setPositiveButton("Yes") { _, _ ->
                contactList.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, contactList.size)
            }
            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            builder.create().show()
        }

        holder.btnEdit.setOnClickListener {
            val intent = Intent(context, AddContactActivity::class.java).apply {
                putExtra("name", contact.name)
                putExtra("email", contact.email)
                putExtra("phone", contact.phone)
                putExtra("position", position) // so you can update later
            }
            (context as MainActivity).startActivityForResult(intent, 2)
        }
    }


    override fun getItemCount(): Int = contactList.size
}
