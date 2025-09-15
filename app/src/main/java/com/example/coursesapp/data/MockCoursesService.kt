package com.example.coursesapp.data

import com.example.coursesapp.data.entities.Course
import retrofit2.Call
import retrofit2.http.GET

interface MockCoursesService {
    @GET
    fun getCoursesList(): Call<List<Course>>
}