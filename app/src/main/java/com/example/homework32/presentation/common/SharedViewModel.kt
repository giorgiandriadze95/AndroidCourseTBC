package com.example.homework32.presentation.common

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class SharedViewModel : ViewModel() {

    private val _bottomSheetAction = MutableSharedFlow<BottomSheetAction>()
    val bottomSheetAction = _bottomSheetAction.asSharedFlow()

    suspend fun setAction(action: BottomSheetAction) {
        _bottomSheetAction.emit(action)
    }
}

sealed class BottomSheetAction {
    object OpenCamera : BottomSheetAction()
    object OpenGallery : BottomSheetAction()
}
