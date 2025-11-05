package com.example.buoi4_homework

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import com.bumptech.glide.Glide

class DogGridAdapter(
    private val context: Context,
    private val dogs: List<Dog>
) : BaseAdapter() {

    override fun getCount(): Int = dogs.size

    override fun getItem(position: Int): Any = dogs[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_dog, parent, false)

        val imageView = view.findViewById<ImageView>(R.id.imageDog)
        val dog = dogs[position]
        Glide.with(context)
            .load(dog.imageUrl)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .error(android.R.drawable.stat_notify_error)
            .centerCrop()
            .into(imageView)
        return view
    }
}

