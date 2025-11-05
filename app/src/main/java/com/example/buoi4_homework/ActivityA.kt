package com.example.buoi4_homework

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.buoi4_homework.databinding.ActivityABinding

class ActivityA : AppCompatActivity() {

    private lateinit var binding: ActivityABinding
    private lateinit var adapter: FolderAdapter
    private val folders = mutableListOf(
        Folder("Tổng hợp tin tức thời sự", "Tổng hợp tin tức thời sự nóng hổi nhất"),
        Folder("Do It Your Self", "Tự làm cùng MTP cực vui"),
        Folder("Cảm hứng sáng tạo", "Sáng tạo mỗi ngày")
    )

    private var editPosition: Int = -1

    private val editLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK && result.data != null && editPosition >= 0) {
            val updated = result.data!!.getParcelableExtra<Folder>("folder")
            if (updated != null) {
                adapter.updateAt(editPosition, updated)
            }
        }
    }

    private val addLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val newFolder = result.data!!.getParcelableExtra<Folder>("folder")
            if (newFolder != null) {
                adapter.add(newFolder)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityABinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = FolderAdapter(folders) { position, item ->
            editPosition = position
            val intent = Intent(this, ActivityB::class.java)
            intent.putExtra("folder", item)
            editLauncher.launch(intent)
        }

        binding.recyclerFolders.layoutManager = LinearLayoutManager(this)
        binding.recyclerFolders.adapter = adapter

        binding.btnAdd.setOnClickListener {
            val intent = Intent(this, ActivityC::class.java)
            addLauncher.launch(intent)
        }
    }
}


