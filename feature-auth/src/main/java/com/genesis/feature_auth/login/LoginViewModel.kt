package com.genesis.feature_auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.genesis.core.validation.Validator
import com.genesis.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        val emailResult = Validator.validateEmail(email)
        _uiState.update { it.copy(
            email = email,
            emailError = emailResult.errorMessage
        ) }
    }

    fun onPasswordChange(password: String) {
        val passwordResult = Validator.validatePassword(password)
        _uiState.update { it.copy(
            password = password,
            passwordError = passwordResult.errorMessage
        ) }
    }

    fun onLoginClick() {
        val currentState = _uiState.value
        val emailResult = Validator.validateEmail(currentState.email)
        val passwordResult = Validator.validatePassword(currentState.password)

        if (!emailResult.isValid || !passwordResult.isValid) {
            _uiState.update { it.copy(
                emailError = emailResult.errorMessage,
                passwordError = passwordResult.errorMessage
            ) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = loginUseCase(currentState.email, currentState.password)
            result.onSuccess {
                _uiState.update { it.copy(isLoading = false, isSuccess = true) }
            }.onFailure { error ->
                val errorMessage = if (error.message?.contains("CONFIGURATION_NOT_FOUND") == true) {
                     "Configuration error. If you enabled Email Enumeration Protection in Firebase, please disable it or set up reCAPTCHA correctly."
                } else {
                    error.message ?: "An unknown error occurred"
                }
                _uiState.update { it.copy(isLoading = false, error = errorMessage) }
            }
        }
    }

    fun resetState() {
        _uiState.update { it.copy(isSuccess = false, error = null) }
    }
}

data class LoginUiState(
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)