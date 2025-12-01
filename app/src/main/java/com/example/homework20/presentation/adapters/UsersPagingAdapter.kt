package com.example.homework20.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homework20.data.model.UserDto
import com.example.homework20.databinding.ItemUserBinding

class UsersPagingAdapter :
    PagingDataAdapter<UserDto, UsersPagingAdapter.UserVH>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserVH {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserVH(binding)
    }

    override fun onBindViewHolder(holder: UserVH, position: Int) {
        getItem(position)?.let { holder.bind(it) }
    }

    class UserVH(private val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(user: UserDto) {
            binding.tvName.text = "${user.first_name} ${user.last_name}"
            binding.ivAvatar.load(user.avatar)
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<UserDto>() {
            override fun areItemsTheSame(old: UserDto, new: UserDto) = old.id == new.id
            override fun areContentsTheSame(old: UserDto, new: UserDto) = old == new
        }
    }
}