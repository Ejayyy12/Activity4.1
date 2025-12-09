package com.example.myapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp.data.ItemModel

/**
 * Simple RecyclerView adapter that uses android.R.layout.simple_list_item_1 to avoid creating an extra layout file.
 */
class ItemsAdapter(
    private val items: MutableList<ItemModel> = mutableListOf(),
    private val onClick: (ItemModel) -> Unit
) : RecyclerView.Adapter<ItemsAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val text: TextView = itemView.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val model = items[position]
        holder.text.text = model.text
        holder.itemView.setOnClickListener { onClick(model) }
    }

    override fun getItemCount(): Int = items.size

    fun add(item: ItemModel) {
        items.add(item)
        notifyItemInserted(items.size - 1)
    }

    fun clear() {
        items.clear()
        notifyDataSetChanged()
    }
}