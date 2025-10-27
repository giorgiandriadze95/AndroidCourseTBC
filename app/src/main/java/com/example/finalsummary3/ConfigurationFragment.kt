package com.example.finalsummary3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.finalsummary3.databinding.FragmentConfigurationBinding

class ConfigurationFragment : Fragment() {

    private var _binding: FragmentConfigurationBinding? = null
    private val binding get() = _binding!!

    private val dimensions = (3..5).toList() // [3, 4, 5]

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConfigurationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = DimensionSpinnerAdapter(requireContext(), dimensions)
        binding.sDimension.adapter = adapter

        binding.btnStartGame.setOnClickListener {
            val selectedIndex = binding.sDimension.selectedItemPosition
            val dimension = dimensions[selectedIndex]

            (activity as? MainActivity)?.startGame(dimension)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}