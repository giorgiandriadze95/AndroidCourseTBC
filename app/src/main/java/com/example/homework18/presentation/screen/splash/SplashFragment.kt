package com.example.homework18.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework18.databinding.FragmentSplashBinding
import com.example.homework18.presentation.common.BaseFragment
import com.example.homework18.presentation.screen.welcome.WelcomeFragment

class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()

    override fun bind() {
        observeAuthenticationStatus()
    }

    override fun listeners() {

    }

    private fun observeAuthenticationStatus() {
        viewModel.isUserAuthenticated.observe(viewLifecycleOwner) { isAuthenticated ->
            if (isAuthenticated) {
                WelcomeFragment.isHomePage = true
                findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToWelcomeFragment())
            } else {
                WelcomeFragment.isHomePage = false
                findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToWelcomeFragment())
            }
        }
    }
}