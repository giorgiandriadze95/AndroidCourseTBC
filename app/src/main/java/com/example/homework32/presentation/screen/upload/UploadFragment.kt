package com.example.homework32.presentation.screen.upload

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homework32.databinding.FragmentUploadBinding
import com.example.homework32.extension.showSnackBar
import com.example.homework32.presentation.common.BaseFragment
import com.example.homework32.presentation.common.BottomSheetAction
import com.example.homework32.presentation.common.SharedViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream

@AndroidEntryPoint
class UploadFragment : BaseFragment<FragmentUploadBinding>(FragmentUploadBinding::inflate) {

    private val viewModel: UploadViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        bitmap?.let {
            binding.ivBackground.setImageBitmap(it)
            val byteList = getByteListFromBitmap(it)
            viewModel.onEvent(UploadEvent.SetImage(null, byteList))
        }
    }

    private val chooseImageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            result.data?.data?.let { uri ->
                binding.ivBackground.setImageURI(uri)
                val byteList = getByteListFromUri(uri)
                viewModel.onEvent(UploadEvent.SetImage(uri, byteList))
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeState()
        observeSharedViewModel()
    }

    override fun listeners() {
        binding.btnAddImage.setOnClickListener {
            findNavController().navigate(UploadFragmentDirections.actionUploadFragmentToBottomSheetFragment())
        }

        binding.btnUpload.setOnClickListener {
            viewModel.onEvent(UploadEvent.UploadButtonClicked)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    binding.progressBar.isVisible = state.isLoading

                    if (state.imageUri == null && state.imageByteList == null) {
                        binding.ivBackground.setImageResource(0)
                        binding.ivImagePlaceholder.isVisible = true
                        binding.tvTextPlaceholder.isVisible = true
                    } else {
                        binding.ivImagePlaceholder.isVisible = false
                        binding.tvTextPlaceholder.isVisible = false
                    }

                    state.error?.let { errorMessage ->
                        binding.root.showSnackBar(errorMessage)
                    }
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { sideEffect ->
                    when (sideEffect) {
                        is UploadSideEffect.ShowMessage -> {
                            binding.root.showSnackBar(sideEffect.message)
                        }
                        UploadSideEffect.ShowLoader -> {
                            binding.progressBar.isVisible = true
                            binding.tvUploading.isVisible = true
                        }
                        UploadSideEffect.HideLoader -> {
                            binding.progressBar.isVisible = false
                            binding.tvUploading.isVisible = false
                        }
                    }
                }
            }
        }
    }

    private fun observeSharedViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedViewModel.bottomSheetAction.collect { action ->
                    when (action) {
                        BottomSheetAction.OpenCamera -> {
                            takePictureLauncher.launch(null)
                        }
                        BottomSheetAction.OpenGallery -> {
                            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                            chooseImageLauncher.launch(intent)
                        }
                    }
                }
            }
        }
    }

    private fun getByteListFromBitmap(bitmap: Bitmap): List<Byte> {
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)
        return byteArrayOutputStream.toByteArray().toList()
    }

    private fun getByteListFromUri(uri: Uri): List<Byte> {
        val inputStream = requireContext().contentResolver.openInputStream(uri)
        val bitmap = BitmapFactory.decodeStream(inputStream)
        return getByteListFromBitmap(bitmap)
    }

    override fun bind() {

    }
}
