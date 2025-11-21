package com.example.homework20.presentation.screen.splash

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.databinding.FragmentSplashBinding
import com.example.homework20.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.onEvent(SplashEvent.CheckToken)
    }

    override fun bind() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collect { effect ->
                when (effect) {
                    SplashSideEffect.NavigateToLogin -> {
                        findNavController().navigate(
                            SplashFragmentDirections.actionSplashToLogin()
                        )
                    }

                    SplashSideEffect.NavigateToHome -> {
                        findNavController().navigate(
                            SplashFragmentDirections.actionSplashToHome()
                        )
                    }
                }
            }
        }
    }

    override fun listeners() {}
}