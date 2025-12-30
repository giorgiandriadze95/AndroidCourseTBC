package com.example.homework28.domain.usecase

import com.example.homework28.domain.model.Category
import com.example.homework28.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(query: String): Flow<List<Category>> {
        return repository.getCategories().map {
            if (query.isEmpty()) {
                it
            } else {
                it.filter { category ->
                    category.name.contains(query, ignoreCase = true)
                }
            }
        }
    }
}
