package com.example.a2810training.screen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

data class FieldUiState(
    val field: Field,
    val value: String = ""
)

class FormViewModel(application: Application) : AndroidViewModel(application) {
    private val _rows = MutableStateFlow<List<List<FieldUiState>>>(emptyList())
    val rows: StateFlow<List<List<FieldUiState>>> = _rows

    init {
        loadFromAssets()
    }

    private fun loadFromAssets() {
        viewModelScope.launch {
            val ctx = getApplication<Application>()
            val text = ctx.assets.open("Fields.json").bufferedReader().use { it.readText() }
            val parsed = Json { ignoreUnknownKeys = true }.decodeFromString<List<List<Field>>>(text)
            _rows.value = parsed.map { row -> row.map { FieldUiState(it, "") } }
        }
    }

    fun updateValue(fieldId: Long, newValue: String) {
        _rows.value = _rows.value.map { row ->
            row.map { if (it.field.id == fieldId) it.copy(value = newValue) else it }
        }
    }

    fun collectAndValidate(): Result<Map<Long, String>> {
        val map = mutableMapOf<Long, String>()
        _rows.value.forEach { row ->
            row.forEach { fu ->
                val v = fu.value.trim()
                if (fu.field.required && v.isEmpty()) {
                    return Result.failure(Exception("არ არის შევსებული ფილდი (${fu.field.hint})"))
                }
                if (v.isNotEmpty()) map[fu.field.id] = v
            }
        }
        return Result.success(map)
    }
}
