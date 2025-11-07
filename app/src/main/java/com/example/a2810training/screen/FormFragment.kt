package com.example.a2810training.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a2810training.common.BaseFragment
import com.example.a2810training.common.Constants
import com.example.a2810training.databinding.FragmentFormBinding
import com.example.a2810training.extension.showSnackBar
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FormFragment : BaseFragment<FragmentFormBinding>(FragmentFormBinding::inflate) {

    private val vm: FormViewModel by viewModels()
    private lateinit var adapter: FormAdapter

    override fun bind() {
        adapter = FormAdapter { id, value -> vm.updateValue(id, value) }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            vm.rows.collectLatest { rows ->
                adapter.submitList(rows.flatten())
            }
        }

        binding.btnRegister.setOnClickListener {
            val result = vm.collectAndValidate()
            if (result.isSuccess) {
                val data = result.getOrNull().orEmpty()
                val formatted = data.entries.joinToString("\n") { "${it.key} = ${it.value}" }
                binding.root.showSnackBar("${Constants.MSG_FILLED_FIELDS}\n$formatted")
            } else {
                binding.root.showSnackBar(result.exceptionOrNull()?.message ?: Constants.MSG_ERROR)
            }
        }
    }

    override fun listeners() {
    }
}
