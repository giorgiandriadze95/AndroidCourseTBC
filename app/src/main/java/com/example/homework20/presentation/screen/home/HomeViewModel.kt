package com.example.homework20.presentation.screen.homeimport

import androidx.lifecycle.ViewModel

androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.homework20.data.paging.UsersPagingSource
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val usersPagingSource: UsersPagingSource
) : ViewModel() {

    val users = Pager(
        config = PagingConfig(
            pageSize = 10,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { usersPagingSource }
    ).flow.cachedIn(viewModelScope)

}
