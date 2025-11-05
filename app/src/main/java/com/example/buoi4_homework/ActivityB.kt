package com.example.buoi4_homework

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.buoi4_homework.databinding.ActivityBBinding

class ActivityB : AppCompatActivity() {

    private lateinit var binding: ActivityBBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val folder = intent.getParcelableExtra<Folder>("folder")
        if (folder != null) {
            binding.edtName.setText(folder.name)
            binding.edtDesc.setText(folder.description)
        }

        binding.btnSave.setOnClickListener {
            val updated = Folder(
                name = binding.edtName.text.toString(),
                description = binding.edtDesc.text.toString()
            )
            val data = Intent().putExtra("folder", updated)
            setResult(RESULT_OK, data)
            finish()
        }
    }
}


