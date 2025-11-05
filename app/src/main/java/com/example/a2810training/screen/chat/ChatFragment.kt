package com.example.a2810training.screen.chat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a2810training.common.BaseFragment
import com.example.a2810training.databinding.FragmentChatBinding

class ChatFragment : BaseFragment<FragmentChatBinding>(FragmentChatBinding::inflate) {

    private val viewModel: ChatViewModel by viewModels()
    private lateinit var adapter: ChatAdapter

    override fun bind() {
        adapter = ChatAdapter(emptyList())
        binding.rvChat.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChat.adapter = adapter

        viewModel.messages.observe(viewLifecycleOwner) { list ->
            adapter.updateData(list)
            binding.rvChat.scrollToPosition(list.lastIndex)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun listeners() {
        binding.btnSend.setOnClickListener {
            val text = binding.etMessage.text.toString()
            viewModel.addMessage(text)
            binding.etMessage.text?.clear()
        }

        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }
}