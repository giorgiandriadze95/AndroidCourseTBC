package com.example.homework28.presentation.screen.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.homework28.databinding.FragmentLocationDetailsBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class LocationDetailsBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentLocationDetailsBottomSheetBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLocationDetailsBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}