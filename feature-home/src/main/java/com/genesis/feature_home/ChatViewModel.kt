package com.genesis.feature_home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.genesis.domain.model.MessageDomain
import com.genesis.domain.usecase.GetCurrentUserIdUseCase
import com.genesis.domain.usecase.GetMessagesUseCase
import com.genesis.domain.usecase.SendMessageUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel(
    private val getMessagesUseCase: GetMessagesUseCase,
    private val sendMessageUseCase: SendMessageUseCase,
    private val getCurrentUserIdUseCase: GetCurrentUserIdUseCase
) : ViewModel() {

    private val _messages = MutableStateFlow<List<MessageDomain>>(emptyList())
    val messages: StateFlow<List<MessageDomain>> = _messages.asStateFlow()
    
    private val _currentUserId = MutableStateFlow<String?>(null)
    val currentUserId: StateFlow<String?> = _currentUserId.asStateFlow()

    init {
        _currentUserId.value = getCurrentUserIdUseCase()
    }

    fun loadMessages(otherUserId: String) {
        viewModelScope.launch {
            getMessagesUseCase(otherUserId).collect { messageList ->
                _messages.value = messageList
            }
        }
    }

    fun sendMessage(otherUserId: String, text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            sendMessageUseCase(otherUserId, text)
        }
    }
}