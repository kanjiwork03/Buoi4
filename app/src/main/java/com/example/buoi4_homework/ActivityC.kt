package com.example.buoi4_homework

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.buoi4_homework.databinding.ActivityBBinding

class ActivityC : AppCompatActivity() {

    private lateinit var binding: ActivityBBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Reuse layout of B
        binding = ActivityBBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Thêm thư mục"

        binding.btnSave.setOnClickListener {
            val newFolder = Folder(
                name = binding.edtName.text.toString(),
                description = binding.edtDesc.text.toString()
            )
            val data = Intent().putExtra("folder", newFolder)
            setResult(RESULT_OK, data)
            finish()
        }
    }
}


