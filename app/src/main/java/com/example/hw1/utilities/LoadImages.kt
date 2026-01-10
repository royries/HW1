package com.example.hw1.utilities

import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.example.hw1.R

class LoadImages private constructor(context: Context) {

    companion object {
        @Volatile
        private var instance: LoadImages? = null

        fun getInstance(context: Context): LoadImages {
            return instance ?: synchronized(this) {
                instance ?: LoadImages(context.applicationContext).also { instance = it }
            }
        }
    }

    fun loadImage(source: String, imageView: ImageView) {
        Glide.with(imageView.context)
            .load(source)
            .placeholder(R.drawable.ic_launcher_background) // placeholder if image fails
            .centerCrop()
            .into(imageView)
    }
}