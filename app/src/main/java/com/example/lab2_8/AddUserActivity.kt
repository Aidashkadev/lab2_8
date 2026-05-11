package com.example.lab2_8

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.example.lab2_8.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {
    lateinit var addUserBinding: ActivityAddUserBinding
    val database: FirebaseDatabase = FirebaseDatabase.getInstance()
    val myRef: DatabaseReference = database.reference.child("MyUsers")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        addUserBinding = ActivityAddUserBinding.inflate(layoutInflater)
        val view = addUserBinding.root
        setContentView(view)

        addUserBinding.sendButton.setOnClickListener {
            addUserToDb()
        }
    }

    private fun addUserToDb() {
        val user = User(
            id = myRef.push().key.toString(),
            name = addUserBinding.editTextName.text.toString(),
            age = addUserBinding.editTextAge.text.toString().toInt(),
            email = addUserBinding.editTextEmail.text.toString(),
        )

        myRef.child(user.id).setValue(user).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(
                    application,
                    "The new user has been added.",
                    Toast.LENGTH_LONG
                ).show()

            } else {
                Toast.makeText(
                    application,
                    task.exception.toString(),
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}