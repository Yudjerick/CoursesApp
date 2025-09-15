package com.example.coursesapp.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.coursesapp.R
import com.example.coursesapp.data.entities.Course

class CoursesAdapter(private val courses: List<Course>):
    RecyclerView.Adapter<CoursesAdapter.ViewHolder>() {
    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val titleText : TextView = view.findViewById(R.id.course_title)
        val descriptionText : TextView = view.findViewById(R.id.course_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.course_item, parent, false)
        return ViewHolder(itemView)
    }

    override fun getItemCount(): Int = courses.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.titleText.text = courses[position].title
        holder.descriptionText.text = courses[position].text
    }
}