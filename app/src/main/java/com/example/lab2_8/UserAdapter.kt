package com.example.lab2_8

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.example.lab2_8.databinding.UserLayoutBinding

class UserAdapter(
    val context: Context,
    val userList: ArrayList<User>
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val myRef: DatabaseReference = database.reference.child("MyUsers")

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = UserLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = userList[position]

        holder.adapter.textView.text = user.name
        holder.adapter.textView2.text = user.age.toString()
        holder.adapter.textView3.text = user.email

        // Кнопка Edit — открываем EditUserActivity с данными юзера
        holder.adapter.editButton.setOnClickListener {
            val intent = Intent(context, EditUserActivity::class.java).apply {
                putExtra("userId", user.id)
                putExtra("userName", user.name)
                putExtra("userAge", user.age)
                putExtra("userEmail", user.email)
            }
            context.startActivity(intent)
        }

        // Кнопка Delete — подтверждение и удаление
        holder.adapter.deleteButton.setOnClickListener {
            AlertDialog.Builder(context)
                .setTitle("Delete User")
                .setMessage("Are you sure you want to delete ${user.name}?")
                .setPositiveButton("Yes") { _, _ ->
                    myRef.child(user.id).removeValue()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount(): Int = userList.size

    inner class UserViewHolder(val adapter: UserLayoutBinding) :
        RecyclerView.ViewHolder(adapter.root)
}
