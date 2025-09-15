package com.example.coursesapp.data

import android.util.Log
import com.example.coursesapp.data.entities.Course
import retrofit2.Retrofit
import retrofit2.await
import retrofit2.converter.gson.GsonConverterFactory
import java.util.Date
import javax.inject.Inject

interface CoursesRepository{
    suspend fun getCoursesList(): List<Course>
}

class CoursesRepositoryImpl @Inject constructor() : CoursesRepository {
    override suspend fun getCoursesList(): List<Course> {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/u/0/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val coursesService = retrofit.create(MockCoursesService::class.java)
        return coursesService.getCoursesList().await().courses
        //return listOf(Course(1, "AAAAA", "uhuufhuhfuh", "111", "99",
        //    Date(2000,1,1), false, Date(2000,1,1)))
    }

}