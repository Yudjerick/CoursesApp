package com.example.coursesapp.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.coursesapp.R
import com.example.coursesapp.data.entities.Course

class CoursesAdapter: ListAdapter<Course, CoursesAdapter.ViewHolder>(CoursesAdapter.DiffCallback()) {
    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val titleText : TextView = view.findViewById(R.id.course_title)
        val descriptionText : TextView = view.findViewById(R.id.course_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.course_item, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.titleText.text = getItem(position).title
        holder.descriptionText.text = getItem(position).text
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