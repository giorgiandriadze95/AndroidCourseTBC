package com.example.homework28.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework28.R
import com.example.homework28.databinding.FragmentSplashBinding
import com.example.homework28.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(SplashContract.Event.OnStart)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collectLatest { effect ->
                when (effect) {
                    SplashContract.SideEffect.NavigateToCategory -> {
                        findNavController().navigate(
                            R.id.action_splashFragment_to_categoryFragment
                        )
                    }
                }
            }
        }
    }

    override fun listeners() {

    }
}