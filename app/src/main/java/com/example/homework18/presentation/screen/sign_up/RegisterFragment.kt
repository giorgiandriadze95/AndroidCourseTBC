package com.example.homework18.presentation.screen.sign_up

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework18.databinding.FragmentRegisterBinding
import com.example.homework18.presentation.common.BaseFragment
import com.example.homework18.presentation.extension.showSnackBar
import com.example.homework18.presentation.screen.welcome.WelcomeFragment

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun bind() {
        observe()
    }

    override fun listeners() {
        with(binding) {
            btnRegister.setOnClickListener {
                val email = etEmail.text.toString()
                val password = etPassword.text.toString()

                viewModel.register(email, password)
            }
        }
    }

    private fun observe() {
        viewModel.validationError.observe(viewLifecycleOwner) { errorMessage ->
            binding.root.showSnackBar(errorMessage)
        }

        viewModel.registerStatus.observe(viewLifecycleOwner) { result ->
            result.onSuccess { token ->
                binding.root.showSnackBar("Registration Successful! Token: $token")

                WelcomeFragment.isHomePage = true
                findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToWelcomeFragment())
            }.onFailure { throwable ->
                binding.root.showSnackBar("Registration Failed: ${throwable.message}")
            }
        }
    }
}