package com.example.buoi4_homework

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.buoi4_homework.databinding.ActivityDogDetailBinding

class DogDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDogDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDogDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name") ?: "Dog"
        val breed = intent.getStringExtra("breed") ?: "Unknown"
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""

        title = name
        binding.textName.text = name
        binding.textBreed.text = breed
        Glide.with(this).load(imageUrl).centerCrop().into(binding.imageDetail)
    }
}


