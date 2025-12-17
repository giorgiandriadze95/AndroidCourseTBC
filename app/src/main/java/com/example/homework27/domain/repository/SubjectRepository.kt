package com.example.homework27.domain.repository

import com.example.homework27.domain.model.Subject

interface SubjectRepository {
    fun getSubjects(): List<Subject>
}