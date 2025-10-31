package com.example.homework14.screen.orders

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework14.databinding.ItemOrderBinding
import com.example.homework14.util.Constants
import java.text.SimpleDateFormat
import java.util.*

class OrderAdapter(
    private var orders: List<OrderItem>,
    private val onClick: (OrderItem) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(private val binding: ItemOrderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        @SuppressLint("SetTextI18n")
        fun bind(order: OrderItem) {
            binding.tvOrderNumber.text = order.orderNumber
            binding.tvTrackingNumber.text = "${Constants.TRACKING_NUMBER} ${order.trackingNumber}"
            binding.tvQuantity.text = "${Constants.QUANTITY} ${order.quantity}"
            binding.tvSubtotal.text = "${Constants.SUBTOTAL}${order.subtotal}"
            binding.tvStatus.text = order.status.name
            binding.tvDate.text = formatDate(order.date)

            binding.btnDetails.setOnClickListener { onClick(order) }
        }

        private fun formatDate(time: Long): String {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            return sdf.format(Date(time))
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun getItemCount() = orders.size

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: List<OrderItem>) {
        orders = newList
        notifyDataSetChanged()
    }
}
