package com.example.coursesapp.ui.adapters

import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import com.example.coursesapp.R
import com.example.coursesapp.data.entities.Course
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegate
import java.text.SimpleDateFormat
import java.util.Locale

fun courseAdapterDelegate(onBookmarkClick: (Int) -> Unit) = adapterDelegate<Course, Any>(R.layout.course_item){
    val titleText : TextView = findViewById(R.id.course_title)
    val descriptionText : TextView = findViewById(R.id.course_description)
    val priceText: TextView = findViewById(R.id.course_price)
    val bookMark: ImageView = findViewById(R.id.bookmark)
    val startDate: TextView = findViewById(R.id.course_start_date)
    val rating: TextView = findViewById(R.id.course_rating)
    bind { diffPayloads ->
        titleText.text = item.title
        descriptionText.text = item.text
        val formatter = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
        val formattedDate = formatter.format(item.startDate)
        startDate.text = formattedDate
        priceText.text = item.price
        rating.text = item.rate
        bookMark.setImageResource(
            if(item.hasLike) R.drawable.ic_bookmark_fill else R.drawable.ic_bookmark
        )
        bookMark.setOnClickListener { onBookmarkClick(layoutPosition) }
    }
}