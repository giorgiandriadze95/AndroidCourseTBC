package com.example.homework28.presentation.screen.category

import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework28.databinding.FragmentCategoryBinding
import com.example.homework28.presentation.common.BaseFragment
import com.example.homework28.presentation.screen.category.adapter.CategoryAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CategoryFragment : BaseFragment<FragmentCategoryBinding>(FragmentCategoryBinding::inflate) {

    private val viewModel: CategoryViewModel by viewModels()
    private val adapter by lazy { CategoryAdapter() }

    override fun bind() {
        binding.rvCategories.layoutManager = LinearLayoutManager(context)
        binding.rvCategories.adapter = adapter
    }

    override fun listeners() {
        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            viewModel.search(text.toString())
        }
    }

    override fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filteredCategoriesState.collect {
                    adapter.submitList(it)
                }
            }
        }
    }
}