package com.rafael.firstapplication_2

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rafael.firstapplication_2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val editTextEmail = binding.editText
        val editTextPassword = binding.editPassword
        val button = binding.button

        button.setOnClickListener {
            val email = editTextEmail.text.toString()
            val senha = editTextPassword.text.toString()

            Toast.makeText(
                this,
                "Email: $email\nSenha: $senha",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
