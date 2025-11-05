package com.example.buoi4_homework

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HarryPotterActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var list: ListView
    private lateinit var toggle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_harry_potter)

        recycler = findViewById(R.id.recyclerBooks)
        list = findViewById(R.id.listBooks)
        toggle = findViewById(R.id.btnToggle)

        val books = listOf(
            HarryPotterBook("Harry Potter - hình Internet", R.drawable.harrypotter1),
            HarryPotterBook("Harry Potter - tập 1", R.drawable.harrypotter1),
            HarryPotterBook("Harry Potter - tập 2", R.drawable.harrypotter2),
            HarryPotterBook("Harry Potter - tập 3", R.drawable.harrypotter3),
            HarryPotterBook("Harry Potter - tập 4", R.drawable.harrypotter4),
            HarryPotterBook("Harry Potter - tập 5", R.drawable.harrypotter5),
            HarryPotterBook("Harry Potter - tập 6", R.drawable.harrypotter6),
            HarryPotterBook("Harry Potter - tập 7", R.drawable.harrypotter7),
            HarryPotterBook("Harry Potter - tập 8", R.drawable.harrypotter8)
        )

        // RecyclerView (grid)
        recycler.layoutManager = GridLayoutManager(this, 2)
        recycler.adapter = HarryPotterAdapter(books)

        // ListView (titles)
        list.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            books.map { it.title }
        )

        toggle.setOnClickListener {
            val usingRecycler = recycler.visibility == android.view.View.VISIBLE
            if (usingRecycler) {
                recycler.visibility = android.view.View.GONE
                list.visibility = android.view.View.VISIBLE
            } else {
                list.visibility = android.view.View.GONE
                recycler.visibility = android.view.View.VISIBLE
            }
        }
    }
}


