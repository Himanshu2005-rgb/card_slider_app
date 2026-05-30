package com.example.inheritance

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.inheritance.model.Anime

class MainActivity : AppCompatActivity() {
    private val data = mutableListOf<Anime>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.rec)

        data.add(Anime(R.drawable.img1, "Spider-Man 1", "Movie-Poster 1"))
        data.add(Anime(R.drawable.img2, "Master of the Universe", "Movie-Poster 2"))
        data.add(Anime(R.drawable.img3, "The Odyssey", "Movie-Poster 3"))
        data.add(Anime(R.drawable.img4, "Silver Wolf", "Video Game"))
        data.add(Anime(R.drawable.img5, "Forest", "Nature"))
        data.add(Anime(R.drawable.img6, "Nature", "Nature"))
        data.add(Anime(R.drawable.img7, "Bike", "Movie-Poster 7"))
        data.add(Anime(R.drawable.img8, "Anime", "Movie-Poster 8"))
        data.add(Anime(R.drawable.img9, "Spider-Man 2", "Movie-Poster 9"))
        data.add(Anime(R.drawable.img10, "Spider-Man 3", "Movie-Poster 10"))

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = Adapter(data)
    }
}
