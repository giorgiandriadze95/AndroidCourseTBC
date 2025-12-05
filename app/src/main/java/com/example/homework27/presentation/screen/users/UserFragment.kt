package com.example.homework27.presentation.screen.users

import android.Manifest
import android.os.Bundle
import android.view.View
import androidx.annotation.RequiresPermission
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework27.databinding.FragmentUserBinding // უნდა შექმნათ FragmentUserBinding
import com.example.homework27.extension.isNetworkAvailable
import com.example.homework27.extension.showSnackBar
import com.example.homework27.presentation.common.BaseFragment
import com.example.homework27.presentation.screen.users.adapter.UserAdapter // უნდა შექმნათ UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UserFragment : BaseFragment<FragmentUserBinding>(FragmentUserBinding::inflate) {

    private val viewModel: UserViewModel by viewModels()
    private val userAdapter by lazy { UserAdapter() }

    @RequiresPermission(Manifest.permission.ACCESS_NETWORK_STATE)
    override fun bind() {
        binding.rvUsers.adapter = userAdapter
        viewModel.onEvent(UserEvents.NetworkStatusChanged(requireContext().isNetworkAvailable()))
    }

    override fun listeners() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.onEvent(UserEvents.RefreshUsers)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeState()
        observeSideEffect()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    userAdapter.submitList(state.users)
                    binding.swipeRefreshLayout.isRefreshing = state.isLoading

                    binding.tvNetworkStatus.text =
                        if (state.isOnline) "You are online." else "You are offline."
                    binding.tvNetworkStatus.visibility = View.VISIBLE

                    binding.rvUsers.alpha = if (state.isLoading) 0.5f else 1.0f
                }
            }
        }
    }

    private fun observeSideEffect() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { sideEffect ->
                    when (sideEffect) {
                        is UserSideEffect.ShowError -> binding.root.showSnackBar(sideEffect.message)
                    }
                }
            }
        }
    }
}