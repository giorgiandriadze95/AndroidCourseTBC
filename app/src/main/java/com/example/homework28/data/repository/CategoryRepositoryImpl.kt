package com.example.homework28.data.repository

import com.example.homework28.data.mapper.toDomain
import com.example.homework28.data.model.CategoryDto
import com.example.homework28.data.remote.CategoryApiService
import com.example.homework28.domain.model.Category
import com.example.homework28.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val apiService: CategoryApiService
) : CategoryRepository {

    override fun getCategories(): Flow<List<Category>> = flow {
        val nestedCategories = apiService.getCategories()
        val flatCategories = flattenCategories(nestedCategories)
        val domainCategories = flatCategories.map { it.toDomain() }
        emit(domainCategories)
    }

    private fun flattenCategories(categories: List<CategoryDto>): List<CategoryDto> {
        val flatList = mutableListOf<CategoryDto>()
        for (category in categories) {
            flatList.add(category)
            category.children?.let {
                if (it.isNotEmpty()) {
                    flatList.addAll(flattenCategories(it))
                }
            }
        }
        return flatList
    }
}
