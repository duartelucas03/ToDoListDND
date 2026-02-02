package br.com.dnd.ToDoListLogin.ui.states

import br.com.dnd.ToDoListLogin.models.Task

data class TasksListUiState(
    val tasks: List<Task> = emptyList(),
    val onTaskDoneChange: (Task) -> Unit = {},
)
