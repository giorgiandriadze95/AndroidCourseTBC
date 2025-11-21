package com.example.homework20.presentation.screen.chatlist.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework20.R
import com.example.homework20.data.model.ChatDto
import com.example.homework20.data.model.MessageType
import com.example.homework20.databinding.ItemChatRowBinding

class ChatListAdapter : ListAdapter<ChatDto, ChatListAdapter.ChatViewHolder>(ChatDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ChatViewHolder(private val binding: ItemChatRowBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(chat: ChatDto) {
            with(binding) {
                tvOwnerName.text = chat.owner

                tvLastMessage.text = chat.lastMessage

                tvLastActive.text = chat.lastActive

                if (chat.unreadMessages != null && chat.unreadMessages > 0) {
                    tvUnreadCount.text = chat.unreadMessages.toString()
                    tvUnreadCount.visibility = View.VISIBLE
                    tvLastMessage.setTextColor(itemView.context.getColor(R.color.white))
                } else {
                    tvUnreadCount.visibility = View.GONE
                    tvLastMessage.setTextColor(itemView.context.getColor(R.color.search))
                }
                ivAvatar.load(chat.image) {
                    crossfade(true)
                    placeholder(R.drawable.bg_avatar)
                    error(R.drawable.bg_avatar)
                }

                handleMessageType(chat.lastMessageType)
            }
        }

        private fun handleMessageType(type: MessageType?) {
            with(binding) {
                when (type) {
                    MessageType.TEXT -> {
                        ivMessageTypeIcon.visibility = View.GONE
                    }

                    MessageType.FILE -> {
                        ivMessageTypeIcon.visibility = View.VISIBLE
                        ivMessageTypeIcon.setImageResource(R.drawable.ic_file)
                    }

                    MessageType.VOICE -> {
                        ivMessageTypeIcon.visibility = View.VISIBLE
                        ivMessageTypeIcon.setImageResource(R.drawable.ic_voice)
                    }

                    null -> {
                        ivMessageTypeIcon.visibility = View.GONE
                    }
                }
            }
        }
    }

    class ChatDiffCallback : DiffUtil.ItemCallback<ChatDto>() {
        override fun areItemsTheSame(oldItem: ChatDto, newItem: ChatDto): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ChatDto, newItem: ChatDto): Boolean {
            return oldItem == newItem
        }
    }
}