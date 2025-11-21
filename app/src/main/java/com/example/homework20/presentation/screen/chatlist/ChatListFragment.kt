package com.example.homework20.presentation.screen.chatlist

import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework20.databinding.FragmentChatListBinding
import com.example.homework20.presentation.common.BaseFragment
import com.example.homework20.presentation.extension.showSnackBar
import com.example.homework20.presentation.screen.chatlist.adapter.ChatListAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatListFragment : BaseFragment<FragmentChatListBinding>(FragmentChatListBinding::inflate) {

    private val viewModel: ChatListViewModel by viewModels()
    private val chatListAdapter by lazy { ChatListAdapter() }

    override fun bind() {
        setupRecyclerView()
        observeViewModel()
    }

    override fun listeners() {
        setupSearchListener()

        binding.btnFilter.setOnClickListener {
            binding.root.showSnackBar("ფილტრის ღილაკზე დაჭერა")
        }
    }


    private fun setupRecyclerView() {
        binding.rvChatList.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = chatListAdapter
        }
    }

    private fun setupSearchListener() {
        binding.etSearch.doOnTextChanged { text, _, _, _ ->
            viewModel.searchChats(text.toString())
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.chatListState.collect { state ->
                    when (state) {
                        is ChatListState.Loading -> {

                        }
                        is ChatListState.Success -> {
                            chatListAdapter.submitList(state.chats)
                        }
                        is ChatListState.Error -> {
                            binding.root.showSnackBar(state.message)
                        }
                    }
                }
            }
        }
    }
}