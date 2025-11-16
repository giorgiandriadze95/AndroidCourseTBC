package com.example.homework17.presentation.screen.addnewcard

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.homework17.App
import com.example.homework17.data.model.CardModel
import com.example.homework17.data.model.CardType
import com.example.homework17.databinding.FragmentAddNewCardBinding
import com.example.homework17.presentation.common.BaseFragment
import com.example.homework17.presentation.common.ViewModelFactory
import com.example.homework17.presentation.extension.isFieldEmpty
import com.example.homework17.presentation.extension.showSnackBar

class AddNewCardFragment :
    BaseFragment<FragmentAddNewCardBinding>(FragmentAddNewCardBinding::inflate) {

    private val repository by lazy {
        (requireActivity().application as App).cardRepository
    }

    private val viewModel: AddNewCardViewModel by viewModels {
        ViewModelFactory(repository)
    }

    override fun bind() {
        binding.rbMastercard.isChecked = true
    }

    override fun listeners() {
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnAddCard.setOnClickListener {
            if (validateFields()) {
                addNewCard()
            }
        }
    }

    private fun validateFields(): Boolean {
        val cardHolderName = binding.etCardholderName.text.toString()
        val cardNumber = binding.etCardNumber.text.toString()
        val expires = binding.etExpires.text.toString()
        val cvv = binding.etCvv.text.toString()

        if (cardHolderName.isFieldEmpty() || cardNumber.isFieldEmpty() || expires.isFieldEmpty() || cvv.isFieldEmpty()) {
            binding.root.showSnackBar("ყველა ველი უნდა შეავსოთ.")
            return false
        }

        val cleanedCardNumber = cardNumber.replace(" ", "")
        if (cleanedCardNumber.length != 16) {
            binding.root.showSnackBar("ბარათის ნომერი უნდა იყოს 16 ციფრი.")
            return false
        }

        if (expires.length != 5 || expires[2] != '/') {
            binding.root.showSnackBar("ვადის ფორმატი უნდა იყოს MM/YY.")
            return false
        }

        if (cvv.length != 3) {
            binding.root.showSnackBar("CVV უნდა იყოს 3 ციფრი.")
            return false
        }

        return true
    }

    private fun addNewCard() {
        val newCard = CardModel(
            type = if (binding.rbVisa.isChecked) CardType.VISA else CardType.MASTERCARD,
            cardNumber = binding.etCardNumber.text.toString().trim(),
            cardHolderName = binding.etCardholderName.text.toString().trim().uppercase(),
            validThru = binding.etExpires.text.toString().trim(),
            cvv = binding.etCvv.text.toString().trim()
        )

        viewModel.addNewCard(newCard)
        binding.root.showSnackBar("ბარათი წარმატებით დაემატა!")
        findNavController().popBackStack()
    }
}