package com.example.vincentgutierrez_photogallery

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Vincent Gutierrez
// Performance Assessment - Photo Gallery
// December 8, 2026

class PhotoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo)

        supportActionBar?.hide()

        // Keep content clear of system bars
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val padding = (16 * resources.displayMetrics.density).toInt()

            view.setPadding(
                bars.left + padding,
                bars.top + padding,
                bars.right + padding,
                bars.bottom + padding
            )
            insets
        }

        // Connect the layout components
        val imgLargePhoto = findViewById<ImageView>(
            R.id.imgLargePhoto
        )

        val txtPhotoName = findViewById<TextView>(
            R.id.txtPhotoName
        )

        val btnBack = findViewById<Button>(
            R.id.btnBack
        )

        // Receive the selected image and name
        val imageId = intent.getIntExtra(
            "imageId", R.drawable.img_eagle
        )

        val imageName = intent.getStringExtra(
            "imageName"
        ) ?: "Bald Eagle"

        // Display the enlarged photo
        imgLargePhoto.setImageResource(imageId)
        imgLargePhoto.contentDescription = imageName
        txtPhotoName.text = imageName

        // Return to the photo gallery
        btnBack.setOnClickListener {
            finish()
        }
    }
}
