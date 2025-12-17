package com.example.homework27.presentation.screen.tutorlist

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework27.databinding.FragmentTutorListBinding
import com.example.homework27.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class TutorListFragment : BaseFragment<FragmentTutorListBinding>(FragmentTutorListBinding::inflate) {

    private val viewModel: TutorListViewModel by viewModels()
    private lateinit var subjectAdapter: SubjectAdapter

    override fun bind() {
        setupAdapters()
        viewModel.onEvent(TutorListEvent.LoadInitialData)
    }

    override fun listeners() {

    }

    override fun setupObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    handleState(state)
                }
            }
        }
    }

    private fun setupAdapters() {
        subjectAdapter = SubjectAdapter(onChipClicked = { subjectName ->
            viewModel.onEvent(TutorListEvent.SubjectChipClicked(subjectName))
        })
        binding.rvSubjectFilter.adapter = subjectAdapter

    }

    private fun handleState(state: TutorListState) {
        subjectAdapter.submitList(state.subjectChips)
    }
}