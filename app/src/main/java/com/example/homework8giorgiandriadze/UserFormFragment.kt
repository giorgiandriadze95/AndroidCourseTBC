package com.example.homework8giorgiandriadze

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.homework8giorgiandriadze.databinding.FragmentUserFormBinding

class UserFormFragment : Fragment() {
    private var _binding: FragmentUserFormBinding? = null
    private val binding get() = _binding!!

    private var currentAction: UserAction = UserAction.ADD
    private var existingUser: UserData? = null

    companion object {
        const val USER_KEY = "user_key"
        const val ACTION_KEY = "action_key"

        fun newInstance(action: UserAction, user: UserData? = null): UserFormFragment {
            val fragment = UserFormFragment()
            val args = Bundle().apply {
                putSerializable(ACTION_KEY, action)
                putParcelable(USER_KEY, user)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setup()
    }

    private fun setup() = with(binding) {
        currentAction = arguments?.getSerializable(ACTION_KEY) as? UserAction ?: UserAction.ADD
        existingUser = arguments?.getParcelable(USER_KEY)

        if (currentAction == UserAction.UPDATE && existingUser != null) {
            etFirstname.setText(existingUser!!.firstname)
            etLastname.setText(existingUser!!.lastname)
            etAge.setText(existingUser!!.age.toString())
            etEmail.setText(existingUser!!.email)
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

            parentFragmentManager.setFragmentResult(
                "user_result", Bundle().apply {
                    putParcelable(USER_KEY, user)
                    putSerializable(ACTION_KEY, currentAction)
                })
            parentFragmentManager.popBackStack()
        }

        btnRemove.setOnClickListener {
            parentFragmentManager.setFragmentResult(
                "user_remove", Bundle().apply { putParcelable(USER_KEY, existingUser) })
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
