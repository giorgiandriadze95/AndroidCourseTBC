package com.example.homework17.presentation.screen.deletecard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.homework17.databinding.FragmentDeleteCardBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class DeleteCardBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentDeleteCardBottomSheetBinding? = null
    private val binding get() = _binding!!

    private var cardIdToDelete: Int = -1
    private var onConfirmDelete: ((Int) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDeleteCardBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cardIdToDelete = arguments?.getInt(KEY_CARD_ID) ?: -1

        binding.tvConfirmationText.text = "ნამდვილად გსურთ არჩეული ბარათის წაშლა?"

        binding.btnYes.setOnClickListener {
            if (cardIdToDelete != -1) {
                onConfirmDelete?.invoke(cardIdToDelete)
            }
            dismiss()
        }

        binding.btnNo.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val KEY_CARD_ID = "card_id"

        fun newInstance(cardId: Int, onConfirm: (Int) -> Unit): DeleteCardBottomSheetFragment {
            return DeleteCardBottomSheetFragment().apply {
                arguments = Bundle().apply {
                    putInt(KEY_CARD_ID, cardId)
                }
                onConfirmDelete = onConfirm
            }
        }
    }
}