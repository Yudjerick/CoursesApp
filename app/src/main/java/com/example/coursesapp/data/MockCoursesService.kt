package com.example.coursesapp.data

import com.example.coursesapp.data.entities.Course
import com.example.coursesapp.data.entities.CoursesResponse
import retrofit2.Call
import retrofit2.http.GET

interface MockCoursesService {
    @GET("uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    fun getCoursesList(): Call<CoursesResponse>
}