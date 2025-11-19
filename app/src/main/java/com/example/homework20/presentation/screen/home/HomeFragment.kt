package com.example.homework20.presentation.screen.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework20.data.repository.AuthRepositoryImpl
import com.example.homework20.databinding.FragmentHomeBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import kotlinx.coroutines.launch

class HomeFragment :
    BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels {
        HomeViewModelFactory(AuthRepositoryImpl())
    }

    private val adapter = UsersAdapter(emptyList())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvUsers.layoutManager = LinearLayoutManager(requireContext())
        binding.rvUsers.adapter = adapter

        viewModel.onEvent(HomeEvent.LoadUsers)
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
                    is HomeSideEffect.ShowSnackbar -> {
                        binding.root.showSnackBar(effect.message)
                    }
                }
            }
        }
    }

    override fun listeners() {

    }

    private fun updateUI(state: HomeState) = with(binding) {

        progressBar.visibility =
            if (state.isLoading) View.VISIBLE else View.GONE

        if (state.users.isNotEmpty()) {
            adapter.submitList(state.users)
        }
    }
}