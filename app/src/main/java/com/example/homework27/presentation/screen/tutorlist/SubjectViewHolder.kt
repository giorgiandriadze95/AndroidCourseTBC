package com.example.homework27.presentation.screen.tutorlist

import androidx.recyclerview.widget.RecyclerView
import com.example.homework27.databinding.ItemSubjectChipBinding
import com.example.homework27.domain.model.Subject

class SubjectViewHolder(
    private val binding: ItemSubjectChipBinding,
    private val onChipClicked: (subjectName: String) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(subject: Subject) {
        binding.tvSubjectChip.text = subject.name
        binding.tvSubjectChip.isSelected = subject.isSelected

        binding.tvSubjectChip.setOnClickListener {
            onChipClicked(subject.name)
        }
    }
}