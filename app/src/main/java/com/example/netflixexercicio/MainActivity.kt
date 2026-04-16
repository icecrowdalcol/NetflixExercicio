package com.example.netflixexercicio

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.netflixexercicio.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button2.setOnClickListener {
            Toast.makeText(this, getString(R.string.lista_toast), Toast.LENGTH_SHORT).show()
        }
        binding.button3.setOnClickListener {
            Toast.makeText(this, getString(R.string.detalhes_toast), Toast.LENGTH_SHORT).show()
        }
        binding.buttonAssistir.setOnClickListener {
            Toast.makeText(this, getString(R.string.assistir_toast), Toast.LENGTH_SHORT).show()
        }
    }
}
