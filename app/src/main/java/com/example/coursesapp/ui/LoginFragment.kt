package com.example.coursesapp.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.NotificationCompat.Action
import com.example.coursesapp.R
import com.example.coursesapp.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.loginButton.setOnClickListener { login() }
        binding.okButton.setOnClickListener{ openOkLink() }
        binding.vkButton.setOnClickListener{ openVkLink() }
    }

    fun login(){
        val intent = Intent(activity, BottomNavActivity::class.java)
        startActivity(intent)
    }

    fun openOkLink(){
        openLink("https://ok.ru/")
    }

    fun openVkLink(){
        openLink("https://vk.com/")
    }

    private fun openLink(link: String){
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
        startActivity(intent)
    }
}