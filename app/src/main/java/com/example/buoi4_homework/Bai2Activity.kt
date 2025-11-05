package com.example.buoi4_homework

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.buoi4_homework.databinding.ActivityBai2Binding

class Bai2Activity : AppCompatActivity() {

    private lateinit var binding: ActivityBai2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBai2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val sampleDogs = listOf(
            Dog("Buddy", "Mix", "https://images.unsplash.com/photo-1517423440428-a5a00ad493e8?auto=format&fit=crop&w=600&q=80"),
            Dog("Bella", "Corgi", "https://images.unsplash.com/photo-1548199973-03cce0bbc87b?q=80&w=600&auto=format&fit=crop"),
            Dog("Charlie", "Dalmatian", "https://images.unsplash.com/photo-1543466835-00a7907e9de1?q=80&w=600&auto=format&fit=crop"),
            Dog("Max", "Poodle", "https://images.unsplash.com/photo-1546527868-ccb7ee7dfa6a?q=80&w=600&auto=format&fit=crop"),
            Dog("Lucy", "Shiba", "https://images.unsplash.com/photo-1568572933382-74d440642117?q=80&w=600&auto=format&fit=crop"),
            Dog("Cooper", "Husky", "https://images.unsplash.com/photo-1518020382113-a7e8fc38eac9?q=80&w=600&auto=format&fit=crop"),
            Dog("Daisy", "Beagle", "https://images.unsplash.com/photo-1507146426996-ef05306b995a?q=80&w=600&auto=format&fit=crop"),
            Dog("Milo", "Retriever", "https://images.unsplash.com/photo-1534361960057-19889db9621e?q=80&w=600&auto=format&fit=crop"),
            Dog("Luna", "Pug", "https://images.unsplash.com/photo-1517849845537-4d257902454a?q=80&w=600&auto=format&fit=crop")
        )

        val adapter = DogGridAdapter(this, sampleDogs)
        binding.gridDogs.adapter = adapter

        binding.gridDogs.setOnItemClickListener { _, _, position, _ ->
            val dog = sampleDogs[position]
            val intent = android.content.Intent(this, DogDetailActivity::class.java)
            intent.putExtra("name", dog.name)
            intent.putExtra("breed", dog.breed)
            intent.putExtra("imageUrl", dog.imageUrl)
            startActivity(intent)
        }
    }
}


