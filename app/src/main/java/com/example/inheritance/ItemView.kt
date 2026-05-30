package com.example.inheritance

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemView(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val img: ImageView = itemView.findViewById(R.id.img1)
    val name: TextView = itemView.findViewById(R.id.name)
    val title: TextView = itemView.findViewById(R.id.title)
}
