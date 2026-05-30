package com.example.inheritance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.inheritance.model.Anime

class Adapter(private val data: MutableList<Anime>) : RecyclerView.Adapter<ItemView>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemView {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.items_layout, parent, false)
        return ItemView(view)
    }

    override fun onBindViewHolder(holder: ItemView, position: Int) {
        val anime = data[position]
        holder.img.setImageResource(anime.image)
        holder.name.text = anime.name
        holder.title.text = anime.title
    }

    override fun getItemCount(): Int {
        return data.size
    }
}
