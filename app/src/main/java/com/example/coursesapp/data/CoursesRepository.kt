package com.example.coursesapp.data

import android.util.Log
import com.example.coursesapp.data.entities.Course
import com.example.coursesapp.data.local.AppDatabase
import com.example.coursesapp.data.local.CoursesDao
import retrofit2.Retrofit
import retrofit2.await
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject

interface CoursesRepository{
    suspend fun getCourses(): List<Course>
    suspend fun getFavouriteCourses(): List<Course>
    suspend fun saveCoursesLocal(vararg courses: Course)
}

class CoursesRepositoryImpl @Inject constructor(
    private val dao: CoursesDao
) : CoursesRepository {
    override suspend fun getCourses(): List<Course> {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://drive.usercontent.google.com/u/0/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val coursesService = retrofit.create(MockCoursesService::class.java)
        val courses = coursesService.getCoursesList().await().courses
        dao.insertCourses(*courses.toTypedArray())
        return courses
    }

    override suspend fun getFavouriteCourses(): List<Course> {
        return dao.getFavouriteCourses()
    }

    override suspend fun saveCoursesLocal(vararg courses: Course) {
        try {
            dao.insertCourses(*courses)
        }
        catch (e: Exception){
            Log.e("AAA",e.message!!)
        }

    }


}