package com.example.homework27.presentation.screen.users.adapter

import androidx.recyclerview.widget.RecyclerView
import com.example.homework27.R
import com.example.homework27.databinding.ItemUserBinding
import com.example.homework27.domain.model.User
import com.example.homework27.extension.loadImage

class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(user: User) {
        binding.tvFullName.text = user.fullName
        binding.tvEmail.text = user.email

        binding.ivProfile.loadImage(
            url = user.profileImageUrl,
            placeholderRes = R.drawable.placeholder_profile,
            errorRes = R.drawable.error_image
        )

        binding.tvStatus.text = getStatusText(user.activationStatus)
    }

    private fun getStatusText(status: Int): String {
        return when {
            status < 1 -> "Not Activated"
            status == 1 -> "Online"
            status == 2 -> "Active a few minutes ago"
            status in 3..23 -> "Active a few hours ago"
            else -> "Inactive for a long time"
        }
    }
}