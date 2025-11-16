package com.example.homework17.presentation.screen.payment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homework17.R
import com.example.homework17.data.model.CardModel
import com.example.homework17.data.model.CardType
import com.example.homework17.databinding.ItemCardPlaceholderBinding

class CardPagerAdapter(
    private val onCardLongClick: (CardModel) -> Unit
) : ListAdapter<CardModel, CardPagerAdapter.CardViewHolder>(CardDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardPlaceholderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CardViewHolder(private val binding: ItemCardPlaceholderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(card: CardModel) {

            binding.tvCardNumber.text = card.cardNumber
            binding.tvCardHolderName.text = card.cardHolderName
            binding.tvValidThru.text = card.validThru

            val cardBackgroundRes = when (card.type) {
                CardType.VISA -> R.mipmap.card_visa
                CardType.MASTERCARD -> R.mipmap.card_mastercard
            }
            binding.ivCardBackground.setImageResource(cardBackgroundRes)

            val logoRes = when (card.type) {
                CardType.VISA -> R.drawable.ic_visa
                CardType.MASTERCARD -> R.drawable.ic_mastercard
            }
            binding.ivCardLogo.setImageResource(logoRes)

            binding.root.setOnLongClickListener {
                onCardLongClick(card)
                true
            }
        }
    }

    class CardDiffCallback : DiffUtil.ItemCallback<CardModel>() {
        override fun areItemsTheSame(oldItem: CardModel, newItem: CardModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CardModel, newItem: CardModel): Boolean {
            return oldItem == newItem
        }
    }
}