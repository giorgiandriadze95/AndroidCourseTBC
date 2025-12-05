package com.example.homework27.presentation.screen.cards.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.homework27.R
import com.example.homework27.data.model.WorkspaceDto
import com.example.homework27.databinding.ItemCardBinding

class CardsAdapter : ListAdapter<WorkspaceDto, CardsAdapter.CardViewHolder>(CardDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CardViewHolder(private val binding: ItemCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(workspace: WorkspaceDto) {
            with(binding) {
                txtLocation.text = workspace.location ?: "N/A"
                txtAltitude.text = workspace.altitudeM?.toString()?.let { "$it m" } ?: "N/A"
                txtTitle.text = workspace.title ?: "No Title"
                txtPriceOrRating.text = "$120"

                workspace.image?.let { imageUrl ->
                    Glide.with(itemView.context)
                        .load(imageUrl)
                        .placeholder(R.drawable.your_placeholder_image)
                        .into(imgBackground)
                }
            }
        }
    }
}

class CardDiffCallback : DiffUtil.ItemCallback<WorkspaceDto>() {
    override fun areItemsTheSame(oldItem: WorkspaceDto, newItem: WorkspaceDto): Boolean {
        return oldItem.title == newItem.title
    }

    override fun areContentsTheSame(oldItem: WorkspaceDto, newItem: WorkspaceDto): Boolean {
        return oldItem == newItem
    }
}