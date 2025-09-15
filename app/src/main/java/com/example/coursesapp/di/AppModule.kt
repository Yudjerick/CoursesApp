package com.example.coursesapp.di

import com.example.coursesapp.data.CoursesRepository
import com.example.coursesapp.data.CoursesRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    @Singleton
    fun provideCoursesRepository(): CoursesRepository = CoursesRepositoryImpl()
}