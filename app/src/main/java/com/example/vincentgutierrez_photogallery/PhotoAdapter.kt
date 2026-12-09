package com.example.vincentgutierrez_photogallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

// Vincent Gutierrez
// Performance Assessment - Photo Gallery
// December 8, 2026

class PhotoAdapter(
    private val context: Context,
    private val imageIds: IntArray,
    private val imageNames: Array<String>
) : BaseAdapter() {

    override fun getCount(): Int {
        return imageIds.size
    }

    override fun getItem(position: Int): Any {
        return imageIds[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater
            .from(context)
            .inflate(R.layout.row_item, parent, false)

        val imageView =
            view.findViewById<ImageView>(R.id.imgRowItem)

        val textView =
            view.findViewById<TextView>(R.id.txtRowItem)

        imageView.setImageResource(imageIds[position])
        imageView.contentDescription = imageNames[position]
        textView.text = imageNames[position]

        return view
    }
}
