package com.genesis.feature_home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.genesis.domain.model.UserDomain
import com.genesis.domain.usecase.GetUsersUseCase
import com.genesis.domain.usecase.LogoutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val logoutUseCase: LogoutUseCase,
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _users = MutableStateFlow<List<UserDomain>>(emptyList())
    val users: StateFlow<List<UserDomain>> = _users.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        fetchUsers()
    }

    fun refreshUsers() {
        viewModelScope.launch {
            _isRefreshing.value = true
            // The collection is already observing real-time updates, but a manual refresh
            // could re-trigger the collection if we want, or simply simulate it.
            // Since GetUsersUseCase returns a Flow that stays active, we don't strictly need to "refresh"
            // in the traditional REST sense, but to satisfy the UI pattern:
            
            // We could re-invoke fetchUsers, but that would create a new subscription.
            // Given firestore updates are real-time, the list should effectively be always up to date.
            // The pull-to-refresh here might be redundant for data freshness but useful for UI feedback.
            // Let's just delay slightly to show the spinner then hide it.
            
            kotlinx.coroutines.delay(1000) 
            _isRefreshing.value = false
        }
    }
    
    private fun fetchUsers() {
        viewModelScope.launch {
            getUsersUseCase().collect { userList ->
                _users.value = userList
            }
        }
    }

    fun logout() {
        logoutUseCase()
    }
}