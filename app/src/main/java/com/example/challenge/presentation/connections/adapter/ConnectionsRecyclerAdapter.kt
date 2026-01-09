package com.example.challenge.presentation.connections.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.challenge.databinding.ItemConnectionLayoutBinding
import com.example.challenge.domain.model.GetConnection

class ConnectionsRecyclerAdapter : ListAdapter<GetConnection, ConnectionsRecyclerAdapter.ConnectionViewHolder>(ConnectionDiffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConnectionViewHolder {
        return ConnectionViewHolder(
            ItemConnectionLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ConnectionViewHolder, position: Int) {
        holder.bind()
    }

    inner class ConnectionViewHolder(private val binding: ItemConnectionLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() {
            val connection = getItem(absoluteAdapterPosition)
            binding.tvConnectionName.text = connection.name
        }
    }

    object ConnectionDiffUtil : DiffUtil.ItemCallback<GetConnection>() {
        override fun areItemsTheSame(oldItem: GetConnection, newItem: GetConnection): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GetConnection, newItem: GetConnection): Boolean {
            return oldItem == newItem
        }
    }
}