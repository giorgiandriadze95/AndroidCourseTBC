package com.example.homework20.presentation.screen.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.homework20.data.dto.UserDto
import com.example.homework20.databinding.ItemUserBinding

class UsersAdapter(
    private var users: List<UserDto>
) : RecyclerView.Adapter<UsersAdapter.UserViewHolder>() {

    inner class UserViewHolder(val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        return UserViewHolder(
            ItemUserBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount() = users.size

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val item = users[position]

        holder.binding.tvName.text = "${item.first_name} ${item.last_name}"
        holder.binding.tvEmail.text = item.email

        Glide.with(holder.itemView.context)
            .load(item.avatar)
            .into(holder.binding.ivAvatar)
    }

    fun submitList(newList: List<UserDto>) {
        users = newList
        notifyDataSetChanged()
    }
}