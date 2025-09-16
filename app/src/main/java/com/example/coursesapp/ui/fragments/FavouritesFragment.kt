package com.example.coursesapp.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursesapp.databinding.FragmentFavouritesBinding
import com.example.coursesapp.ui.adapters.CoursesAdapter
import com.example.coursesapp.viewmodel.FavouritesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class FavouritesFragment : Fragment() {
    private var _binding: FragmentFavouritesBinding? = null
    private val binding get() = _binding!!

    private val _viewModel: FavouritesViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavouritesBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.coursesList.layoutManager = LinearLayoutManager(context)
        val adapter = CoursesAdapter({ position -> })
        binding.coursesList.adapter = adapter

        lifecycleScope.launch {
            _viewModel.loadFavouriteCourses()
            _viewModel.courses.collect{ value -> adapter.submitList(value)}
        }
    }
}