package com.example.homework27.presentation.screen.tutorlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.homework27.databinding.ItemSubjectChipBinding
import com.example.homework27.domain.model.Subject

class SubjectAdapter(
    private val onChipClicked: (subjectName: String) -> Unit
) : ListAdapter<Subject, SubjectViewHolder>(SubjectDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val binding = ItemSubjectChipBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SubjectViewHolder(binding, onChipClicked)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}