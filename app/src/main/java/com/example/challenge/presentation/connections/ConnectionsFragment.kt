package com.example.challenge.presentation.connections

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.challenge.databinding.FragmentConnectionsBinding
import com.example.challenge.presentation.connections.adapter.ConnectionsRecyclerAdapter
import com.example.challenge.presentation.event.conection.ConnectionEvent
import com.example.challenge.presentation.extension.showSnackBar
import com.example.challenge.presentation.state.connection.ConnectionState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ConnectionsFragment : Fragment() {

    private var _binding: FragmentConnectionsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ConnectionsViewModel by viewModels()
    private lateinit var connectionsRecyclerAdapter: ConnectionsRecyclerAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConnectionsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        bindViewActionListeners()
        bindObserves()
        viewModel.onEvent(ConnectionEvent.FetchConnections)
    }

    private fun setupRecycler() {
        connectionsRecyclerAdapter = ConnectionsRecyclerAdapter()
        binding.recyclerConnections.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = connectionsRecyclerAdapter
        }
    }

    private fun bindViewActionListeners() {
        binding.btnLogOut.setOnClickListener {
            viewModel.onEvent(ConnectionEvent.LogOut)
        }
    }

    private fun bindObserves() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.connectionState.collect {
                    handleConnectionState(state = it)
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiEvent.collect {
                    handleNavigationEvents(event = it)
                }
            }
        }
    }

    private fun handleConnectionState(state: ConnectionState) {
        binding.loaderInclude.loaderContainer.visibility =
            if (state.isLoading) View.VISIBLE else View.GONE

        state.connections.let { 
            connectionsRecyclerAdapter.submitList(it)
        }

        state.errorMessage?.let {
            binding.root.showSnackBar(message = it)
            viewModel.onEvent(ConnectionEvent.ResetErrorMessage)
        }
    }

    private fun handleNavigationEvents(event: ConnectionsViewModel.ConnectionUiEvent) {
        when (event) {
            is ConnectionsViewModel.ConnectionUiEvent.NavigateToLogIn -> findNavController().navigate(
                ConnectionsFragmentDirections.actionConnectionsFragmentToLogInFragment()
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}