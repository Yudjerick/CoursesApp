package com.example.coursesapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.coursesapp.data.entities.Course

@Dao
interface CoursesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(vararg courses: Course)

    @Query("SELECT * FROM course")
    suspend fun getCourses(): List<Course>

    @Query("SELECT * FROM course WHERE hasLike == 1")
    suspend fun getFavouriteCourses(): List<Course>
}