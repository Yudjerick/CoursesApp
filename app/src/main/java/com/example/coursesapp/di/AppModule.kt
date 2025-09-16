package com.example.coursesapp.di

import android.content.Context
import androidx.room.Room
import com.example.coursesapp.data.CoursesRepository
import com.example.coursesapp.data.CoursesRepositoryImpl
import com.example.coursesapp.data.local.AppDatabase
import com.example.coursesapp.data.local.CoursesDao
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    fun providesAppDatabase(@ApplicationContext context: Context): AppDatabase{
        return Room.databaseBuilder(context, AppDatabase::class.java, "courses_db").build()
    }

    @Provides
    fun providesCoursesDao(db: AppDatabase): CoursesDao{
        return db.coursesDao()
    }

    @Provides
    fun providesCoursesRepository(dao: CoursesDao): CoursesRepository{
        return CoursesRepositoryImpl(dao)
    }
}