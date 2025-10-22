package com.example.homework8giorgiandriadze

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homework8giorgiandriadze.databinding.FragmentUserFormBinding

class UserFormFragment : Fragment() {

    private var _binding: FragmentUserFormBinding? = null
    private val binding get() = _binding!!

    private val args: UserFormFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupForm()
    }

    private fun setupForm() = with(binding) {
        val actionType = args.action
        val existingUser = args.user

        if (actionType == UserAction.UPDATE && existingUser != null) {
            etFirstname.setText(existingUser.firstname)
            etLastname.setText(existingUser.lastname)
            etAge.setText(existingUser.age.toString())
            etEmail.setText(existingUser.email)
            etEmail.isEnabled = false
            btnAction.text = getString(R.string.update_user)
            btnRemove.visibility = View.VISIBLE
        }

        btnAction.setOnClickListener {
            val firstname = etFirstname.text.toString().trim()
            val lastname = etLastname.text.toString().trim()
            val age = etAge.text.toString().toIntOrNull()
            val email = etEmail.text.toString().trim()

            if (firstname.isEmpty() || lastname.isEmpty() || age == null || email.isEmpty()) {
                root.showSnackbar(getString(R.string.please_fill_all_fields), true)
                return@setOnClickListener
            }

            if (!EmailValidator.isValid(email)) {
                root.showSnackbar(getString(R.string.email_format_is_incorrect), true)
                return@setOnClickListener
            }

            val user = UserData(firstname, lastname, age, email)

            findNavController().previousBackStackEntry?.savedStateHandle?.set("user_data", user)
            findNavController().popBackStack()
        }

        btnRemove.setOnClickListener {
            findNavController().previousBackStackEntry?.savedStateHandle?.set("user_remove", existingUser)
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
