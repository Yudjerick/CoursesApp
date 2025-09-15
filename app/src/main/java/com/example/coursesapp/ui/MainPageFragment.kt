package com.example.coursesapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursesapp.R
import com.example.coursesapp.data.CoursesRepository
import com.example.coursesapp.data.CoursesRepositoryImpl
import com.example.coursesapp.data.entities.Course
import com.example.coursesapp.databinding.FragmentMainPageBinding
import com.example.coursesapp.ui.adapters.CoursesAdapter
import com.example.coursesapp.viewmodel.MainPageViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Date

@AndroidEntryPoint
class MainPageFragment : Fragment() {
    private var _binding: FragmentMainPageBinding? = null
    private val binding get() = _binding!!

    private val _viewModel: MainPageViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMainPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.coursesList.layoutManager = LinearLayoutManager(context)
        val adapter = CoursesAdapter()
        binding.coursesList.adapter = adapter

        lifecycleScope.launch {
            _viewModel.loadCourses()
            _viewModel.courses.collect{ value -> adapter.submitList(value)}
        }
    }
}