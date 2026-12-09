package com.example.vincentgutierrez_photogallery

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Vincent Gutierrez
// Performance Assessment - Photo Gallery
// December 8, 2026

class GalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        // Keep content clear of system bars
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            view.setPadding(
                bars.left, bars.top,
                bars.right, bars.bottom
            )
            insets
        }

        // Configure action bar
        supportActionBar?.hide()

        val toolbar = findViewById<Toolbar>(
            R.id.galleryToolbar
        )


        toolbar.title = "Vincent Gutierrez - Photo Gallery"
        toolbar.setTitleTextColor(android.graphics.Color.WHITE)
        toolbar.setLogo(R.mipmap.ic_launcher)

// Reduce the title size to fit the screen
        for (i in 0 until toolbar.childCount) {
            val child = toolbar.getChildAt(i)
            if (child is android.widget.TextView) {
                child.textSize = 14f
            }
        }


        // Animal image resources
        val imageIds = intArrayOf(
            R.drawable.img_eagle,
            R.drawable.img_elephant,
            R.drawable.img_gorilla,
            R.drawable.img_panda,
            R.drawable.img_panther,
            R.drawable.img_polar
        )

        // Animal names
        val imageNames = arrayOf(
            "Bald Eagle",
            "Walking Elephant",
            "Gorilla Eating",
            "Panda Bear",
            "Stalking Panther",
            "Polar Bear and Cubs"
        )

        // Connect images to GridView
        val imagesGrid = findViewById<GridView>(
            R.id.imagesGrid
        )

        imagesGrid.adapter = PhotoAdapter(
            this, imageIds, imageNames
        )

        // Open enlarged image when clicked
        imagesGrid.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(
                this, PhotoActivity::class.java
            )

            intent.putExtra("imageId", imageIds[position])
            intent.putExtra("imageName", imageNames[position])

            startActivity(intent)
        }
    }
}

