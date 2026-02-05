package com.example.exament1
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.exament1.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.nextBtn.setOnClickListener {
            buttonClicked()
        }

    }

    fun buttonClicked() {
        val intent = Intent(this, Layout_Register::class.java)
        val password = binding.editTextPassword.text.toString()

        if (password.length == 8 && password.any { it.isUpperCase() }) {

            val intent = Intent(this, Layout_Register::class.java)
            startActivity(intent)

        } else {

            Toast.makeText(
                this,
                "Debe tener 8 caracteres y al menos una mayúscula",
                Toast.LENGTH_SHORT
            ).show()

        }


    }
}