package com.example.homework20.presentation.screen.log_in

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework20.databinding.FragmentLogInBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import com.example.homework20.presentation.screen.welcome.WelcomeFragment

class LogInFragment : BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {

    private val viewModel: LogInViewModel by viewModels()

    override fun bind() {
        observe()
    }

    override fun listeners() {
        with(binding) {
            btnLogin.setOnClickListener {
                val email = etUserName.text.toString()
                val password = etPassword.text.toString()

                viewModel.logIn(email, password)
            }
        }
    }

    private fun observe() {
        viewModel.validationError.observe(viewLifecycleOwner) { errorMessage ->
            binding.root.showSnackBar(errorMessage)
        }

        viewModel.loginStatus.observe(viewLifecycleOwner) { result ->
            result.onSuccess { token ->
                binding.root.showSnackBar("Login Successful! Token: $token")

                WelcomeFragment.isHomePage = true
                findNavController().navigate(LogInFragmentDirections.actionLogInFragmentToWelcomeFragment())
            }.onFailure { throwable ->
                binding.root.showSnackBar("Login Failed: ${throwable.message}")
            }
        }
    }
}