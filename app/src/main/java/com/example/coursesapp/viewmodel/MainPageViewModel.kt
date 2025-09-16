package com.example.coursesapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coursesapp.data.CoursesRepository
import com.example.coursesapp.data.entities.Course
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainPageViewModel @Inject constructor(private val repository: CoursesRepository): ViewModel()
{
    private val _courses = MutableStateFlow(listOf<Course>())
    val courses = _courses.asStateFlow()

    fun loadCourses(){
        viewModelScope.launch{
            _courses.value = repository.getCourses()
        }
    }

    fun switchLike(position: Int){
        val originallyHasLike = _courses.value[position].hasLike
        val updatedCourse = _courses.value[position].copy(hasLike = !originallyHasLike)
        viewModelScope.launch {
            repository.saveCoursesLocal(updatedCourse)
        }
        _courses.value = _courses.value.mapIndexed{ index, value ->
            if(index == position) updatedCourse
            else value
        }
    }

    fun sortCourses(){
        _courses.value = courses.value.sortedByDescending { it.startDate }
    }
}