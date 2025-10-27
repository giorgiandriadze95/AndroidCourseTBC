package com.example.homework13giorgiandriadze.ui.deliveryaddress

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework13giorgiandriadze.R
import com.example.homework13giorgiandriadze.data.model.DeliveryAddress
import com.example.homework13giorgiandriadze.databinding.ItemAddressBinding

class DeliveryAddressAdapter(
    private val onAddressClicked: (DeliveryAddress) -> Unit,
    private val onEditClicked: (DeliveryAddress) -> Unit,
    private val onLongClick: (DeliveryAddress) -> Unit
) : ListAdapter<DeliveryAddress, DeliveryAddressAdapter.AddressViewHolder>(AddressDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val binding = ItemAddressBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AddressViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AddressViewHolder(private val binding: ItemAddressBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(address: DeliveryAddress) = with(binding) {

            tvType.text = address.type
            tvAddress.text = address.fullAddress
            rbSelect.isChecked = address.isSelected

            val iconResId =
                if (address.type.contains("Office")) R.drawable.ic_office else R.drawable.ic_home
            ivTypeIcon.setImageResource(iconResId)

            btnEdit.isEnabled = address.isSelected
            btnEdit.alpha = if (address.isSelected) 1.0f else 0.5f

            addressContainer.setOnClickListener {
                onAddressClicked(address)
            }

            btnEdit.setOnClickListener {
                if (address.isSelected) onEditClicked(address)
            }

            addressContainer.setOnLongClickListener {
                onLongClick(address)
                true
            }
        }
    }
}

class AddressDiffCallback : DiffUtil.ItemCallback<DeliveryAddress>() {
    override fun areItemsTheSame(oldItem: DeliveryAddress, newItem: DeliveryAddress): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: DeliveryAddress, newItem: DeliveryAddress): Boolean {
        return oldItem == newItem
    }
}