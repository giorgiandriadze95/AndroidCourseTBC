package com.example.homework20.presentation.screen.home

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homework20.data.model.UserDto
import com.example.homework20.databinding.ItemUserBinding
import java.net.URL
import kotlin.concurrent.thread

class UsersAdapter(
    private var users: List<UserDto> = emptyList()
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

        holder.binding.ivAvatar.setImageResource(0)

        thread {
            try {
                val url = URL(item.avatar)
                val bmp = BitmapFactory.decodeStream(url.openStream())

                holder.binding.ivAvatar.post {
                    holder.binding.ivAvatar.setImageBitmap(bmp)
                }
            } catch (e: Exception) {
                holder.binding.ivAvatar.post {
                    holder.binding.ivAvatar.setImageResource(android.R.drawable.sym_def_app_icon)
                }
            }
        }
    }

    fun submitList(newList: List<UserDto>) {
        users = newList
        notifyDataSetChanged()
    }
}