package com.example.homework18.presentation.screen.welcome

import android.view.View
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework18.databinding.FragmentWelcomeBinding
import com.example.homework18.presentation.common.BaseFragment

class WelcomeFragment : BaseFragment<FragmentWelcomeBinding>(FragmentWelcomeBinding::inflate) {

    private val viewModel: WelcomeViewModel by viewModels()

    companion object {
        var isHomePage: Boolean = false
    }

    override fun bind() {
        if (isHomePage) {
            binding.btnRegister.visibility = View.GONE
            binding.btnLogin.visibility = View.GONE
            binding.btnLogOut.visibility = View.VISIBLE
            binding.tvWelcome.text = "Welcome Home!"
        } else {
            binding.btnRegister.visibility = View.VISIBLE
            binding.btnLogin.visibility = View.VISIBLE
            binding.btnLogOut.visibility = View.GONE
            binding.tvWelcome.text = "Welcome"
        }
    }

    override fun listeners() {
        binding.btnRegister.setOnClickListener {
            findNavController().navigate(WelcomeFragmentDirections.actionWelcomeFragmentToRegisterFragment())
        }

        binding.btnLogin.setOnClickListener {
            findNavController().navigate(WelcomeFragmentDirections.actionWelcomeFragmentToLogInFragment())
        }

        binding.btnLogOut.setOnClickListener {
            viewModel.logOut()

            isHomePage = false
            findNavController().navigate(WelcomeFragmentDirections.actionWelcomeFragmentToSplashFragment())
        }
    }
}