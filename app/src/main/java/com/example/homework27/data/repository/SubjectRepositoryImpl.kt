package com.example.homework27.data.repository

import android.content.Context
import com.example.homework27.R
import com.example.homework27.domain.model.Subject
import com.example.homework27.domain.repository.SubjectRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SubjectRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SubjectRepository {

    override fun getSubjects(): List<Subject> {
        val subjectNames = context.resources.getStringArray(R.array.tutor_subjects)

        return subjectNames.map { name ->
            Subject(name = name, isSelected = false)
        }
    }
}