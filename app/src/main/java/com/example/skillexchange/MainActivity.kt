
package com.example.skillexchange

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.skillexchange.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvTitle.text = "Skill-Exchange App"
        binding.tvDescription.text =
            "A barter economy platform for rural technicians to exchange skills and services."
    }
}
