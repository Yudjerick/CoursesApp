package com.example.coursesapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursesapp.R
import com.example.coursesapp.data.entities.Course
import com.example.coursesapp.databinding.FragmentMainPageBinding
import com.example.coursesapp.ui.adapters.CoursesAdapter
import java.util.Date

class MainPageFragment : Fragment() {
    private var _binding: FragmentMainPageBinding? = null
    private val binding get() = _binding!!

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
        binding.coursesList.adapter = CoursesAdapter(listOf(Course(0,"AAAA", "fkfkfkfkkfk"
            , "999", "4.8", Date(2025, 11, 5), false, Date(2025, 11, 5))))
    }
}