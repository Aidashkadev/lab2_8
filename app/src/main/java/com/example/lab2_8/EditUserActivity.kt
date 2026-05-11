package com.example.lab2_8

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.example.lab2_8.databinding.ActivityEditUserBinding

class EditUserActivity : AppCompatActivity() {
    lateinit var binding: ActivityEditUserBinding
    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val myRef: DatabaseReference = database.reference.child("MyUsers")

    private var userId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Получаем данные юзера из Intent
        userId = intent.getStringExtra("userId") ?: ""
        binding.editTextName.setText(intent.getStringExtra("userName"))
        binding.editTextAge.setText(intent.getIntExtra("userAge", 0).toString())
        binding.editTextEmail.setText(intent.getStringExtra("userEmail"))

        binding.updateButton.setOnClickListener {
            updateUser()
        }
    }

    private fun updateUser() {
        val updatedName = binding.editTextName.text.toString()
        val updatedAge = binding.editTextAge.text.toString().toIntOrNull() ?: 0
        val updatedEmail = binding.editTextEmail.text.toString()

        val updatedUser = mapOf(
            "name" to updatedName,
            "age" to updatedAge,
            "email" to updatedEmail
        )

        myRef.child(userId).updateChildren(updatedUser).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "User updated successfully!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
