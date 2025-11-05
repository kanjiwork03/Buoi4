package com.example.buoi4_homework

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FolderAdapter(
    private val items: MutableList<Folder>,
    private val onItemClick: (position: Int, item: Folder) -> Unit
) : RecyclerView.Adapter<FolderAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.textName)
        val desc: TextView = itemView.findViewById(R.id.textDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_folder, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.name.text = item.name
        holder.desc.text = item.description
        holder.itemView.setOnClickListener { onItemClick(position, item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateAt(position: Int, folder: Folder) {
        items[position] = folder
        notifyItemChanged(position)
    }

    fun add(folder: Folder) {
        items.add(0, folder)
        notifyItemInserted(0)
    }
}

