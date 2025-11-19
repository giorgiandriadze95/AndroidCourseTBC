package com.example.homework20.presentation.screen.sign_up

import android.os.Bundle
import android.view.View
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework20.data.repository.AuthRepositoryImpl
import com.example.homework20.databinding.FragmentRegisterBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import kotlinx.coroutines.launch

class RegisterFragment :
    BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels {
        RegisterViewModelFactory(AuthRepositoryImpl())
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeState()
        observeEffects()
    }

    override fun bind() {

    }

    override fun listeners() {

    }

    private fun setupListeners() = with(binding) {

        etEmail.addTextChangedListener {
            viewModel.onEvent(RegisterEvent.EmailChanged(it.toString()))
            validateButton()
        }

        etPassword.addTextChangedListener {
            viewModel.onEvent(RegisterEvent.PasswordChanged(it.toString()))
            validateButton()
        }

        etRepeatPassword.addTextChangedListener {
            validateButton()
        }

        btnRegisterSubmit.setOnClickListener {
            if (etPassword.text.toString() != etRepeatPassword.text.toString()) {
                root.showSnackBar("Passwords do not match")
                return@setOnClickListener
            }
            viewModel.onEvent(RegisterEvent.Submit)
        }

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun validateButton() = with(binding) {
        btnRegisterSubmit.isEnabled =
            etEmail.text?.isNotEmpty() == true &&
                    etPassword.text?.isNotEmpty() == true &&
                    etRepeatPassword.text?.isNotEmpty() == true
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                updateUI(state)
            }
        }
    }

    private fun updateUI(state: RegisterState) = with(binding) {

        progressBar.visibility =
            if (state.isLoading) View.VISIBLE else View.GONE

        etEmail.error = state.emailError
        etPassword.error = state.passwordError
    }

    private fun observeEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.effect.collect { effect ->
                when (effect) {

                    is RegisterSideEffect.NavigateBackToLogin -> {
                        sendDataBackToLogin()
                        findNavController().navigateUp()
                    }

                    is RegisterSideEffect.ShowSnackbar -> {
                        binding.root.showSnackBar(effect.message)
                    }
                }
            }
        }
    }

    private fun sendDataBackToLogin() = with(binding) {
        setFragmentResult(
            "register_result",
            Bundle().apply {
                putString("email", etEmail.text.toString())
                putString("password", etPassword.text.toString())
            }
        )
    }
}