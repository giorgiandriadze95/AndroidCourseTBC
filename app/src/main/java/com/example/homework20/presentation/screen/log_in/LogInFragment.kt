package com.example.homework20.presentation.screen.log_in

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.data.local.AppDataStore
import com.example.homework20.data.repository.AuthRepositoryImpl
import com.example.homework20.databinding.FragmentLogInBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import kotlinx.coroutines.launch

class LogInFragment :
    BaseFragment<FragmentLogInBinding>(FragmentLogInBinding::inflate) {

    private val viewModel: LoginViewModel by viewModels {
        LoginViewModelFactory(
            AuthRepositoryImpl(),
            AppDataStore(requireContext())
        )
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
                    is LoginSideEffect.NavigateToHome -> {
                        findNavController().navigate(
                            LogInFragmentDirections.actionLoginToHome()
                        )
                    }

                    is LoginSideEffect.ShowSnackbar -> {
                        binding.root.showSnackBar(effect.message)
                    }
                }
            }
        }

        setFragmentResultListener("register_result") { _, bundle ->
            val email = bundle.getString("email", "")
            val password = bundle.getString("password", "")

            binding.etEmail.setText(email)
            binding.etPassword.setText(password)

            validateButton()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collect { effect ->
                when (effect) {
                    is LoginSideEffect.NavigateToHome -> {
                        findNavController().navigate(
                            LogInFragmentDirections.actionLoginToHome()
                        )
                    }

                    is LoginSideEffect.ShowSnackbar -> {
                        binding.root.showSnackBar(effect.message)
                    }
                }
            }
        }
    }

    override fun listeners() = with(binding) {

        // text listeners
        etEmail.addTextChangedListener {
            viewModel.onEvent(LoginEvent.EmailChanged(it.toString()))
            validateButton()
        }

        etPassword.addTextChangedListener {
            viewModel.onEvent(LoginEvent.PasswordChanged(it.toString()))
            validateButton()
        }

        btnLogin.setOnClickListener {
            viewModel.onEvent(LoginEvent.Submit)
        }

        btnRegister.setOnClickListener {
            findNavController().navigate(
                LogInFragmentDirections.actionLoginToRegister()
            )
        }
    }

    private fun validateButton() = with(binding) {
        btnLogin.isEnabled =
            etEmail.text?.isNotEmpty() == true &&
                    etPassword.text?.isNotEmpty() == true
    }

    private fun updateUI(state: LoginState) = with(binding) {

        progressBar.visibility =
            if (state.isLoading) View.VISIBLE else View.GONE

        etEmail.error = state.emailError
        etPassword.error = state.passwordError
    }
}