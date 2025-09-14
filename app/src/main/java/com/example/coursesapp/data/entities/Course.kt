package com.example.coursesapp.data.entities

import java.util.Date

data class Course(
    val id : Long,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: Date,
    val hasLike: Boolean,
    val publishDate: Date
)