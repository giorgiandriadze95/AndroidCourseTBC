package com.example.homework27.presentation.screen.tutorlist

import androidx.recyclerview.widget.DiffUtil
import com.example.homework27.domain.model.Subject

class SubjectDiffCallback : DiffUtil.ItemCallback<Subject>() {

    override fun areItemsTheSame(oldItem: Subject, newItem: Subject): Boolean {
        return oldItem.name == newItem.name
    }

    override fun areContentsTheSame(oldItem: Subject, newItem: Subject): Boolean {
        return oldItem == newItem
    }
}