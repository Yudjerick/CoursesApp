package com.example.coursesapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.coursesapp.data.CoursesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainPageViewModel @Inject constructor(
    private val repository: CoursesRepository
): ViewModel()
{

}