package com.example.coursesapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity
data class Course(
    @PrimaryKey
    val id : Long,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: Date,
    val hasLike: Boolean,
    val publishDate: Date
)