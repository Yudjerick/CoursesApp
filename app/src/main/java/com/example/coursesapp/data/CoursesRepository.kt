package com.example.coursesapp.data

import com.example.coursesapp.data.entities.Course

interface CoursesRepository{
    fun getCoursesList(): List<Course>
}

class CoursesRepositoryImpl: CoursesRepository {
    override fun getCoursesList(): List<Course> {
        TODO("Not yet implemented")
    }

}