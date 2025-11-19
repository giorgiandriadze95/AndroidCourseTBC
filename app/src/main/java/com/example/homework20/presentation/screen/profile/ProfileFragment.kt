package com.example.homework20.presentation.screen.profile

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.data.local.AppDataStore
import com.example.homework20.databinding.FragmentProfileBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import kotlinx.coroutines.launch

class ProfileFragment :
    BaseFragment<FragmentProfileBinding>(FragmentProfileBinding::inflate) {

    private val viewModel: ProfileViewModel by viewModels {
        ProfileViewModelFactory(AppDataStore(requireContext()))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    override fun bind() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collect { effect ->
                when (effect) {
                    ProfileSideEffect.NavigateToLogin -> {
                        findNavController().navigate(
                            ProfileFragmentDirections.actionProfileToLogin()
                        )
                    }

                    is ProfileSideEffect.ShowSnackbar -> {
                        binding.root.showSnackBar(effect.message)
                    }
                }
            }
        }
    }

    override fun listeners() = with(binding) {
        btnLogout.setOnClickListener {
            viewModel.onEvent(ProfileEvent.LogoutClicked)
        }
    }

    private fun updateUI(state: ProfileState) = with(binding) {
        progressBar.visibility =
            if (state.isLoading) View.VISIBLE else View.GONE

        btnLogout.isEnabled = !state.isLoading
    }
}