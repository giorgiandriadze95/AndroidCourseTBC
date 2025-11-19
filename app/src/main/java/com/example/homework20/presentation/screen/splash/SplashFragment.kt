package com.example.homework20.presentation.screen.splash

import android.os.Bundle
import android.view.View
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.databinding.FragmentSplashBinding
import com.example.homework20.presentation.common.BaseFragment
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            delay(1000)

            val token = app.dataStore.getToken()

            if (token.isNullOrBlank()) {
                findNavController().navigate(
                    SplashFragmentDirections.actionSplashToLogin()
                )
            } else {
                findNavController().navigate(
                    SplashFragmentDirections.actionSplashToHome()
                )
            }
        }
    }

    override fun bind() {

    }

    override fun listeners() {

    }
}
