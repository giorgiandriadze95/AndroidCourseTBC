package com.example.homework17.presentation.screen.payment

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework17.App
import com.example.homework17.R
import com.example.homework17.databinding.FragmentPaymentBinding
import com.example.homework17.presentation.common.BaseFragment
import com.example.homework17.presentation.common.ViewModelFactory
import com.example.homework17.presentation.screen.deletecard.DeleteCardBottomSheetFragment

class PaymentFragment : BaseFragment<FragmentPaymentBinding>(FragmentPaymentBinding::inflate) {

    private val repository by lazy {
        (requireActivity().application as App).cardRepository
    }

    private val viewModel: PaymentViewModel by viewModels {
        ViewModelFactory(repository)
    }

    private val cardAdapter by lazy {
        CardPagerAdapter { card ->
            showDeleteCardConfirmation(card.id)
        }
    }

    override fun bind() {
        binding.vpCards.adapter = cardAdapter
        viewModel.cards.observe(viewLifecycleOwner) { cards ->
            cardAdapter.submitList(cards)
        }
    }

    override fun listeners() {
        binding.tvAddNew.setOnClickListener {
            findNavController().navigate(R.id.action_paymentFragment_to_addNewCardFragment)
        }
    }

    private fun showDeleteCardConfirmation(cardId: Int) {
        val bottomSheet = DeleteCardBottomSheetFragment.newInstance(cardId) { idToDelete ->
            viewModel.deleteCard(idToDelete)
        }
        bottomSheet.show(childFragmentManager, bottomSheet.tag)
    }
}