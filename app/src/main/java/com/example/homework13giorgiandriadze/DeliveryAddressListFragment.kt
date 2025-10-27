package com.example.homework13giorgiandriadze.ui.deliveryaddress

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.homework13giorgiandriadze.R
import com.example.homework13giorgiandriadze.databinding.FragmentDeliveryAddressListBinding
import com.example.homework13giorgiandriadze.ui.deliveryaddress.DeliveryAddressViewModel

class DeliveryAddressListFragment : Fragment(R.layout.fragment_delivery_address_list) {

    private var _binding: FragmentDeliveryAddressListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DeliveryAddressViewModel by activityViewModels()
    private lateinit var addressAdapter: DeliveryAddressAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDeliveryAddressListBinding.bind(view)

        setupRecyclerView()
        setupListeners()
        setupObservers()
    }

    private fun setupRecyclerView() {
        addressAdapter = DeliveryAddressAdapter(
            onAddressClicked = { address ->
                viewModel.selectAddress(address.id)
            },
            onEditClicked = { address ->
                val action =
                    DeliveryAddressListFragmentDirections.actionToNavAddEditAddressFragment(address.id)
                findNavController().navigate(action)
            },
            onLongClick = { address ->
                viewModel.deleteAddress(address.id)
            }
        )

        binding.rvAddresses.apply {
            adapter = addressAdapter
        }
    }

    private fun setupListeners() {
        binding.btnAddNewAddress.setOnClickListener {
            val action =
                DeliveryAddressListFragmentDirections.actionToNavAddEditAddressFragment(addressId = null)
            findNavController().navigate(action)
        }

        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun setupObservers() {
        viewModel.addresses.observe(viewLifecycleOwner) { addressesList ->
            addressAdapter.submitList(addressesList)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}