package br.com.dnd.ToDoListLogin.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.dnd.ToDoListLogin.authentication.FirebaseAuthRepository
import br.com.dnd.ToDoListLogin.ui.states.SignInUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInViewModel(
    private val repository: FirebaseAuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { currentState ->
            currentState.copy(
                onUserChange = { user ->
                    _uiState.update {
                        it.copy(user = user)
                    }
                },
                onPasswordChange = { password ->
                    _uiState.update {
                        it.copy(password = password)
                    }
                },
                onTogglePasswordVisibility = {
                    _uiState.update {
                        it.copy(isShowPassword = !it.isShowPassword)
                    }
                }
            )
        }
    }

    /** Gemini - início
     * Prompt: altere esse trecho para que faça uma validação do campo de usuário e senha.
     * O usuário não pode ser vazio e a senha deve ter no mínimo 6 caracteres.
     *
     */
    fun authenticate() {
        val user = _uiState.value.user
        val password = _uiState.value.password

        when {
            user.isBlank() -> {
                _uiState.update {
                    it.copy(errorMessage = "Usuário não pode ser vazio")
                }
            }

            password.length < 6 -> {
                _uiState.update {
                    it.copy(errorMessage = "Senha deve ter no mínimo 6 caracteres")
                }
            }

            else -> {
                viewModelScope.launch {
                    try {
                        repository.signIn(user, password)
                        _uiState.update {
                            it.copy(
                                isAuthenticated = true,
                                errorMessage = null
                            )
                        }
                    } catch (e: Exception) {
                        _uiState.update {
                            it.copy(
                                isAuthenticated = false,
                                errorMessage = "Usuário ou senha inválidos"
                            )
                        }
                    }
                }
            }
        }
    }

/** Gemini - final **/
}
