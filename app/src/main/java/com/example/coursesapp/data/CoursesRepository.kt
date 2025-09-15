package com.example.coursesapp.data

import com.example.coursesapp.data.entities.Course
import retrofit2.Retrofit
import retrofit2.await

interface CoursesRepository{
    suspend fun getCoursesList(): List<Course>
}

class CoursesRepositoryImpl: CoursesRepository {
    override suspend fun getCoursesList(): List<Course> {
        val retrofit = Retrofit.Builder().baseUrl("https://drive.usercontent.google.com/u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download").build()
        val coursesService = retrofit.create(MockCoursesService::class.java)
        return coursesService.getCoursesList().await()
    }

}