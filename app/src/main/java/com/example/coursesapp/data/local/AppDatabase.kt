package com.example.coursesapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.coursesapp.data.entities.Course

@Database(entities = [Course::class], version = 1)
@TypeConverters(DateConverters::class)
abstract class AppDatabase: RoomDatabase() {
    abstract fun coursesDao(): CoursesDao
}