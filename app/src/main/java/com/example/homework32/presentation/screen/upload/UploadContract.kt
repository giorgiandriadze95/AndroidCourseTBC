package com.example.homework32.presentation.screen.upload

import android.net.Uri

data class UploadState(
    val imageUri: Uri? = null,
    val imageByteList: List<Byte>? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed class UploadEvent {
    data class SetImage(val uri: Uri?, val byteList: List<Byte>) : UploadEvent()
    object UploadButtonClicked : UploadEvent()
}

sealed class UploadSideEffect {
    object ShowLoader : UploadSideEffect()
    object HideLoader : UploadSideEffect()
    data class ShowMessage(val message: String) : UploadSideEffect()
}
