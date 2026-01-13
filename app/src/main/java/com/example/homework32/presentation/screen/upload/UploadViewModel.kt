package com.example.homework32.presentation.screen.upload

import com.example.homework32.presentation.common.BaseViewModel
import com.google.firebase.storage.FirebaseStorage
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class UploadViewModel @Inject constructor(
    private val firebaseStorage: FirebaseStorage
) : BaseViewModel<UploadState, UploadEvent, UploadSideEffect>(UploadState()) {

    override fun onEvent(event: UploadEvent) {
        when (event) {
            is UploadEvent.SetImage -> updateState { it.copy(imageUri = event.uri, imageByteList = event.byteList) }
            UploadEvent.UploadButtonClicked -> uploadImage()
        }
    }

    private fun uploadImage() {
        val byteList = state.value.imageByteList ?: return
        val byteArray = byteList.toByteArray()
        val storageRef = firebaseStorage.reference
        val imageRef = storageRef.child("images/${UUID.randomUUID()}.jpg")

        updateState { it.copy(isLoading = true) }
        emitSideEffect(UploadSideEffect.ShowLoader)

        imageRef.putBytes(byteArray)
            .addOnSuccessListener { 
                updateState { state -> state.copy(isLoading = false, imageUri = null, imageByteList = null) }
                emitSideEffect(UploadSideEffect.HideLoader)
                emitSideEffect(UploadSideEffect.ShowMessage("Image Uploaded Successfully"))
            }
            .addOnFailureListener { e ->
                updateState { state -> state.copy(isLoading = false, error = e.message) }
                emitSideEffect(UploadSideEffect.HideLoader)
                emitSideEffect(UploadSideEffect.ShowMessage("Upload Failed: ${e.message}"))
            }
    }
}
