package com.example.homework27.presentation.screen.cards

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homework27.databinding.FragmentCardsBinding
import com.example.homework27.extension.showSnackBar
import com.example.homework27.presentation.common.BaseFragment
import com.example.homework27.presentation.screen.cards.adapter.CardsAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CardsFragment : BaseFragment<FragmentCardsBinding>(FragmentCardsBinding::inflate) {

    private val viewModel: CardsViewModel by viewModels()
    private lateinit var cardsAdapter: CardsAdapter

    override fun bind() {
        cardsAdapter = CardsAdapter()
        binding.vpCards.adapter = cardsAdapter

        setupViewPager()

        collectFlows()
    }

    override fun listeners() {

    }

    private fun setupViewPager() {
        val offsetPx = resources.getDimensionPixelOffset(com.example.homework27.R.dimen.view_pager_card_offset)
        val pageMarginPx = resources.getDimensionPixelOffset(com.example.homework27.R.dimen.view_pager_card_margin)

        binding.vpCards.setPageTransformer { page, position ->
            val offset = position * -(2 * offsetPx + pageMarginPx)
            page.translationX = offset
        }
    }

    private fun collectFlows() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    handleState(state)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    handleSideEffect(effect)
                }
            }
        }
    }

    private fun handleState(state: CardsState) {
        cardsAdapter.submitList(state.workspaces)
    }

    private fun handleSideEffect(effect: CardsSideEffect) {
        when (effect) {
            is CardsSideEffect.ShowError -> {
                binding.root.showSnackBar(effect.errorMessage)
            }
        }
    }
}