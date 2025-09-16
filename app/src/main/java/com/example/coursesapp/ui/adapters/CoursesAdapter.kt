package com.example.coursesapp.ui.adapters

import android.text.method.DateTimeKeyListener
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.coursesapp.R
import com.example.coursesapp.data.entities.Course
import java.text.SimpleDateFormat
import java.time.format.DateTimeFormatter
import java.util.Locale

class CoursesAdapter(
    private val onBookmarkClick: (Int) -> Unit
): ListAdapter<Course, CoursesAdapter.ViewHolder>(DiffCallback()) {
    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val titleText : TextView = view.findViewById(R.id.course_title)
        val descriptionText : TextView = view.findViewById(R.id.course_description)
        val priceText: TextView = view.findViewById(R.id.course_price)
        val bookMark: ImageView = view.findViewById(R.id.bookmark)
        val startDate: TextView = view.findViewById(R.id.course_start_date)
        val rating: TextView = view.findViewById(R.id.course_rating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.course_item, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.titleText.text = item.title
        holder.descriptionText.text = item.text
        val formatter = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
        val formattedDate = formatter.format(item.startDate)
        holder.startDate.text = formattedDate
        holder.priceText.text = item.price
        holder.rating.text = item.rate
        holder.bookMark.setImageResource(
            if(item.hasLike) R.drawable.ic_bookmark_fill else R.drawable.ic_bookmark
        )
        holder.bookMark.setOnClickListener { onBookmarkClick(position) }
    }

    class DiffCallback: DiffUtil.ItemCallback<Course>(){
        override fun areItemsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Course, newItem: Course): Boolean {
            return oldItem == newItem
        }

    }
}