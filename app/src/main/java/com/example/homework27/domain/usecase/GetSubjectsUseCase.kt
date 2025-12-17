package com.example.homework27.domain.usecase

import com.example.homework27.domain.repository.SubjectRepository
import javax.inject.Inject

class GetSubjectsUseCase @Inject constructor(
    private val repository: SubjectRepository
) {
    operator fun invoke() = repository.getSubjects()
}