package com.example.homework32.presentation.screen.bottomsheet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.homework32.databinding.FragmentBottomSheetBinding
import com.example.homework32.presentation.common.BottomSheetAction
import com.example.homework32.presentation.common.SharedViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class BottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentBottomSheetBinding? = null
    private val binding get() = _binding!!

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listeners()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun listeners() {
        binding.tvCamera.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                sharedViewModel.setAction(BottomSheetAction.OpenCamera)
                findNavController().popBackStack()
            }
        }

        binding.tvGallery.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                sharedViewModel.setAction(BottomSheetAction.OpenGallery)
                findNavController().popBackStack()
            }
        }

        binding.btnCancel.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}
