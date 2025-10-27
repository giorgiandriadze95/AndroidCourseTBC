package com.example.homework13giorgiandriadze.data.source

import com.example.homework13giorgiandriadze.data.model.DeliveryAddress
import com.example.homework13giorgiandriadze.data.source.AddressConstants.FULL_ADDRESS_HOME
import com.example.homework13giorgiandriadze.data.source.AddressConstants.FULL_ADDRESS_OFFICE
import com.example.homework13giorgiandriadze.data.source.AddressConstants.ID_HOME
import com.example.homework13giorgiandriadze.data.source.AddressConstants.ID_OFFICE
import com.example.homework13giorgiandriadze.data.source.AddressConstants.TYPE_HOME
import com.example.homework13giorgiandriadze.data.source.AddressConstants.TYPE_OFFICE
import java.util.UUID

class AddressRepository {
    private val _addresses = mutableListOf(
        DeliveryAddress(
            id = ID_OFFICE,
            type = TYPE_OFFICE,
            fullAddress = FULL_ADDRESS_OFFICE,
            isSelected = false
        ),
        DeliveryAddress(
            id = ID_HOME,
            type = TYPE_HOME,
            fullAddress = FULL_ADDRESS_HOME,
            isSelected = false
        )
    )

    fun getAllAddresses(): List<DeliveryAddress> = _addresses.toList()

    fun getAddressById(addressId: String): DeliveryAddress? {
        return _addresses.find { it.id == addressId }
    }

    fun addOrUpdateAddress(type: String, fullAddress: String, existingId: String? = null) {
        if (existingId == null) {
            val newAddress = DeliveryAddress(
                id = UUID.randomUUID().toString(),
                type = type,
                fullAddress = fullAddress,
                isSelected = false
            )
            _addresses.add(0, newAddress)
        } else {
            getAddressById(existingId)?.let { existing ->
                val index = _addresses.indexOf(existing)
                _addresses[index] = existing.copy(type = type, fullAddress = fullAddress)
            }
        }
    }

    fun selectAddress(addressId: String) {
        _addresses.forEach {
            it.isSelected = (it.id == addressId)
        }
    }

    fun deleteAddress(addressId: String) {
        _addresses.removeAll { it.id == addressId }
    }
}