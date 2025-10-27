package com.example.homework13giorgiandriadze.ui.deliveryaddress

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.homework13giorgiandriadze.data.model.DeliveryAddress
import com.example.homework13giorgiandriadze.data.source.AddressRepository

class DeliveryAddressViewModel : ViewModel() {

    private val repository = AddressRepository()

    private val _addresses = MutableLiveData<List<DeliveryAddress>>()
    val addresses: LiveData<List<DeliveryAddress>> = _addresses

    init {
        loadAddresses()
    }

    private fun loadAddresses() {
        _addresses.value = repository.getAllAddresses()
    }

    fun selectAddress(addressId: String) {
        repository.selectAddress(addressId)
        loadAddresses()
    }

    fun handleAddOrUpdate(type: String, fullAddress: String, existingId: String? = null) {
        repository.addOrUpdateAddress(type, fullAddress, existingId)
        loadAddresses()
    }

    fun deleteAddress(addressId: String) {
        repository.deleteAddress(addressId)
        loadAddresses()
    }

    fun getAddressForEdit(addressId: String): DeliveryAddress? {
        return repository.getAddressById(addressId)
    }
}