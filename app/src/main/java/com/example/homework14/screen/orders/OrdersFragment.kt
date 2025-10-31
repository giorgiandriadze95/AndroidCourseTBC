package com.example.homework14.screen.orders

import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework14.common.BaseFragment
import com.example.homework14.databinding.FragmentOrdersBinding

class OrdersFragment :
    BaseFragment<FragmentOrdersBinding>(FragmentOrdersBinding::inflate) {

    private lateinit var adapter: OrderAdapter

    private val orders = mutableListOf(
        OrderItem(1, "Order #1524", "IC287368838", 2, 110.0, System.currentTimeMillis()),
        OrderItem(2, "Order #1525", "IC287318997", 3, 230.0, System.currentTimeMillis()),
        OrderItem(3, "Order #1526", "IC237368820", 5, 490.0, System.currentTimeMillis())
    )

    override fun bind() {
        adapter = OrderAdapter(orders) { order ->
            val action = OrdersFragmentDirections
                .actionOrdersFragmentToOrderDetailsFragment(order.id)
            findNavController().navigate(action)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    override fun listeners() {
        findNavController().currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<Pair<Int, OrderStatus>>("updatedStatus")
            ?.observe(viewLifecycleOwner) { (orderId, newStatus) ->
                val index = orders.indexOfFirst { it.id == orderId }
                if (index != -1) {
                    orders[index].status = newStatus
                    adapter.notifyItemChanged(index)
                }
            }
    }
}
