package com.example.homework14.screen.details

import android.annotation.SuppressLint
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.navArgs
import com.example.homework14.R
import com.example.homework14.common.BaseFragment
import com.example.homework14.databinding.FragmentOrderDetailsBinding
import com.example.homework14.util.Constants
import com.example.homework14.screen.orders.OrderStatus
import androidx.navigation.fragment.findNavController

class OrderDetailsFragment :
    BaseFragment<FragmentOrderDetailsBinding>(FragmentOrderDetailsBinding::inflate) {

    private val args by navArgs<OrderDetailsFragmentArgs>()
    private var currentStatus = OrderStatus.PENDING

    @SuppressLint("SetTextI18n")
    override fun bind() {
        val orderId = args.orderId
        binding.tvOrderTitle.text = "${Constants.ORDER_NUMBER}$orderId"
        binding.tvTrackingNumber.text = Constants.TRACKING
        binding.tvQuantity.text = Constants.QUANTITY_NUMBER
        binding.tvSubtotal.text = Constants.SUBTOTAL_NUMBER
        updateStatusText()
    }

    override fun listeners() = with(binding) {
        btnDelivered.setOnClickListener {
            currentStatus = OrderStatus.DELIVERED
            updateStatusText()
            returnToOrders()
        }

        btnCancel.setOnClickListener {
            currentStatus = OrderStatus.CANCELLED
            updateStatusText()
            returnToOrders()
        }
    }

    private fun updateStatusText() = with(binding) {
        when (currentStatus) {
            OrderStatus.PENDING -> {
                tvStatus.text = Constants.STATUS_PENDING
                tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.pending))
            }

            OrderStatus.DELIVERED -> {
                tvStatus.text = Constants.STATUS_DELIVERED
                tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.delivered))
            }

            OrderStatus.CANCELLED -> {
                tvStatus.text = Constants.STATUS_CANCELED
                tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.cancelled))
            }
        }
    }

    private fun returnToOrders() {
        findNavController().previousBackStackEntry
            ?.savedStateHandle
            ?.set("updatedStatus", currentStatus)

        findNavController().popBackStack()
    }
}
