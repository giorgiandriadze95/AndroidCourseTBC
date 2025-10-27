package com.example.homework13giorgiandriadze.ui.deliveryaddress

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homework13giorgiandriadze.R
import com.example.homework13giorgiandriadze.data.model.DeliveryAddress
import com.example.homework13giorgiandriadze.databinding.FragmentAddEditAddressBinding

class AddEditAddressFragment : Fragment(R.layout.fragment_add_edit_address) {

    private var _binding: FragmentAddEditAddressBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DeliveryAddressViewModel by activityViewModels()
    private val args: AddEditAddressFragmentArgs by navArgs()

    private var currentAddress: DeliveryAddress? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentAddEditAddressBinding.bind(view)

        val addressId = args.addressId

        if (addressId != null) {
            currentAddress = viewModel.getAddressForEdit(addressId)
            binding.tvTitle.text = getString(R.string.edit_address)
            binding.btnSave.text = getString(R.string.save_changes)
            loadAddressData(currentAddress)
        } else {
            binding.tvTitle.text = getString(R.string.add_new_address)
            binding.btnSave.text = getString(R.string.add_new_address)
        }

        setupListeners()
    }

    private fun loadAddressData(address: DeliveryAddress?) {
        address?.let {
            binding.etAddressType.setText(it.type)
            binding.etFullAddress.setText(it.fullAddress)
        }
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            val type = binding.etAddressType.text.toString().trim()
            val fullAddress = binding.etFullAddress.text.toString().trim()

            if (type.isEmpty() || fullAddress.isEmpty()) {
                return@setOnClickListener
            }

            viewModel.handleAddOrUpdate(type, fullAddress, currentAddress?.id)

            findNavController().popBackStack()
        }

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}