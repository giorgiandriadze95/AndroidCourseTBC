package com.example.homework28.data.remote

import com.example.homework28.data.model.CategoryDto
import retrofit2.http.GET

interface CategoryApiService {
    @GET("v1/0c08be03-49c2-493b-951c-6ba8a397dc72")
    suspend fun getCategories(): List<CategoryDto>
}
