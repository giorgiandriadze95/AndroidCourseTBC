package com.example.homework27.presentation.screen.register

import android.widget.ArrayAdapter
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework27.R
import com.example.homework27.databinding.FragmentRegisterBinding
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun bind() {
        setupSubjectDropdown()

        collectState()
    }

    override fun listeners() {

    }

    private fun setupSubjectDropdown() {
        val subjects = resources.getStringArray(R.array.tutor_subjects)

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            subjects.toList()
        )

        binding.autoCompleteSubject.setAdapter(adapter)
    }

    private fun collectState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                }
            }
        }
    }
}