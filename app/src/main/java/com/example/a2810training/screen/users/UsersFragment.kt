package com.example.a2810training.screen.users

import com.example.a2810training.R
import com.example.a2810training.common.BaseFragment
import com.example.a2810training.databinding.FragmentUsersBinding

class UsersFragment : BaseFragment<FragmentUsersBinding>(FragmentUsersBinding::inflate) {
    val users = listOf(
        UserItem(
            avatar = R.drawable.ic_launcher_foreground,
            firstName = "nika",
            lastName = "tabatadze",
            age = 31
        ),
        UserItem(
            avatar = R.drawable.ic_launcher_foreground,
            firstName = "giorgi",
            lastName = "andriadze",
            age = 29
        ),
        UserItem(
            avatar = R.drawable.ic_launcher_foreground,
            firstName = "giorgi",
            lastName = "kvinikadze",
            age = 27
        ),
        UserItem(
            avatar = R.drawable.ic_launcher_foreground,
            firstName = "nikoloz",
            lastName = "razmadze",
            age = 19
        ),
        UserItem(
            avatar = R.drawable.ic_launcher_foreground,
            firstName = "sandro",
            lastName = "mamamtavrishvili",
            age = 23
        )
    )

    override fun bind() {

    }

    override fun listeners() {
        TODO("Not yet implemented")
    }

}

