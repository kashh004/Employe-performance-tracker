package com.sixthsense.ept.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sixthsense.ept.data.entity.User
import com.sixthsense.ept.data.entity.UserRole
import com.sixthsense.ept.data.repository.EPTRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null,
    val isLoggedIn: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: EPTRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val prefs = context.getSharedPreferences("ept_auth", Context.MODE_PRIVATE)

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    init {
        checkRememberedLogin()
    }

    private fun checkRememberedLogin() {
        val remembered = prefs.getBoolean("remember_me", false)
        val savedUsername = prefs.getString("saved_username", "") ?: ""
        val savedPassword = prefs.getString("saved_password", "") ?: ""

        if (remembered && savedUsername.isNotBlank() && savedPassword.isNotBlank()) {
            login(savedUsername, savedPassword, rememberMe = true)
        }
    }

    fun getSavedCredentials(): Triple<String, String, Boolean> {
        val remembered = prefs.getBoolean("remember_me", false)
        val username = prefs.getString("saved_username", "") ?: ""
        val password = prefs.getString("saved_password", "") ?: ""
        return Triple(username, password, remembered)
    }

    fun login(username: String, password: String, rememberMe: Boolean = false) {
        if (username.isBlank() || password.isBlank()) {
            _loginState.value = LoginState(error = "Please enter both username and password")
            return
        }

        _loginState.value = LoginState(isLoading = true)

        viewModelScope.launch {
            try {
                val user = repository.login(username.trim(), password.trim())
                if (user != null) {
                    // Save remember me state
                    if (rememberMe) {
                        prefs.edit()
                            .putBoolean("remember_me", true)
                            .putString("saved_username", username.trim())
                            .putString("saved_password", password.trim())
                            .apply()
                    } else {
                        prefs.edit()
                            .putBoolean("remember_me", false)
                            .remove("saved_username")
                            .remove("saved_password")
                            .apply()
                    }
                    _loginState.value = LoginState(user = user, isLoggedIn = true)
                } else {
                    _loginState.value = LoginState(error = "Invalid username or password")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState(error = "Login failed: ${e.message}")
            }
        }
    }

    fun logout() {
        prefs.edit()
            .putBoolean("remember_me", false)
            .remove("saved_username")
            .remove("saved_password")
            .apply()
        _loginState.value = LoginState()
    }

    fun clearError() {
        _loginState.value = _loginState.value.copy(error = null)
    }

    val isAdmin: Boolean
        get() = _loginState.value.user?.role == UserRole.ADMIN

    val currentEmployeeId: Long?
        get() = _loginState.value.user?.employeeId
}
