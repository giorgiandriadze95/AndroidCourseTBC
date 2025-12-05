package com.example.homework27.presentation.screen.splash

import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework27.databinding.FragmentSplashBinding
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    override fun bind() {
        startNavigationDelay()
    }

    override fun listeners() {

    }

    private fun startNavigationDelay() {
        lifecycleScope.launch {
            delay(2000)
            navigateToUsers()
        }
    }

    private fun navigateToUsers() {
        findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToUserFragment())
    }
}