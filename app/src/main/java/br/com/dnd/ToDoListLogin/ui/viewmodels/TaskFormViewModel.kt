package br.com.dnd.ToDoListLogin.ui.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.dnd.ToDoListLogin.models.Task
import br.com.dnd.ToDoListLogin.repositories.TasksRepository
import br.com.dnd.ToDoListLogin.repositories.toTask
import br.com.dnd.ToDoListLogin.ui.states.TaskFormUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

class TaskFormViewModel(
    savedStateHandle: SavedStateHandle,

    /** Gemini - início
     * Prompt: temos um projeto em kotlin, de uma
     * To Do list com cadastro e login atras do firebase.
     * Preciso implementar uma forma de vincular as tasks que estão salvas no room com a autenticação do firebase
     * (tasks cadastradas em um usuário, so devem aparecer para ele)
     *
     */

    private val repository: TasksRepository
) : ViewModel() {

    private val _uiState: MutableStateFlow<TaskFormUiState> =
        MutableStateFlow(TaskFormUiState())
    val uiState = _uiState.asStateFlow()
    private val id: String? = savedStateHandle["taskId"]

    init {
        _uiState.update { currentState ->
            currentState.copy(
                onTitleChange = { title ->
                    _uiState.update {
                        it.copy(title = title)
                    }
                },
                onDescriptionChange = { description ->
                    _uiState.update {
                        it.copy(description = description)
                    }
                },
                topAppBarTitle = "Criando uma tarefa"
            )
        }
        id?.let {
            viewModelScope.launch {
                repository.findById(id)
                    .filterNotNull()
                    .collectLatest { task ->
                        _uiState.update { currentState ->
                            currentState.copy(
                                topAppBarTitle = "Editando tarefa",
                                title = task.title,
                                description = task.description ?: "",
                                isDeleteEnabled = true
                            )
                        }
                    }
            }
        }
    }

/** Gemini - final **/
    suspend fun save() {

        with(_uiState.value) {
            repository.save(
                Task(
                    id = id ?: UUID.randomUUID().toString(),
                    title = title,
                    description = description
                )
            )
        }

    }

    suspend fun delete() {
        id?.let {
            repository.delete(id)
        }
    }

}