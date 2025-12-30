package com.example.homework28.presentation.screen.category.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.homework28.databinding.ItemCategoryBinding
import com.example.homework28.domain.model.Category

class CategoryViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
    fun bind(category: Category) {
        binding.tvTitle.text = category.name

        binding.dot1.visibility = View.GONE
        binding.dot2.visibility = View.GONE
        binding.dot3.visibility = View.GONE
        binding.dot4.visibility = View.GONE

        when (category.childrenCount) {
            1 -> binding.dot1.visibility = View.VISIBLE
            2 -> {
                binding.dot1.visibility = View.VISIBLE
                binding.dot2.visibility = View.VISIBLE
            }
            3 -> {
                binding.dot1.visibility = View.VISIBLE
                binding.dot2.visibility = View.VISIBLE
                binding.dot3.visibility = View.VISIBLE
            }
            else -> {
                if (category.childrenCount > 3) {
                    binding.dot1.visibility = View.VISIBLE
                    binding.dot2.visibility = View.VISIBLE
                    binding.dot3.visibility = View.VISIBLE
                    binding.dot4.visibility = View.VISIBLE
                }
            }
        }
    }
}
