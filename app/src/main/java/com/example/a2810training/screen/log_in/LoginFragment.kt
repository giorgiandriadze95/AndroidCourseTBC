package com.example.a2810training.screen.log_in

import com.example.a2810training.common.BaseFragment
import com.example.a2810training.databinding.FragmentLoginBinding

class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    override fun bind() {
        binding.btnLogin.text = "fhdgfjd"
    }

    override fun listeners() {
        binding.btnLogin.setOnClickListener {

        }
    }

}