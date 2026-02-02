package br.com.dnd.ToDoListLogin.ui.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import br.com.dnd.ToDoListLogin.models.Task
import br.com.dnd.ToDoListLogin.ui.screens.TasksListScreen
import br.com.dnd.ToDoListLogin.ui.states.TasksListUiState
import br.com.dnd.ToDoListLogin.ui.viewmodels.TasksListViewModel
import org.koin.androidx.compose.koinViewModel

const val tasksListRoute = "tasksList"

fun NavGraphBuilder.tasksListScreen(
    onNavigateToNewTaskForm: () -> Unit,
    onNavigateToEditTaskForm: (Task) -> Unit
) {
    composable(tasksListRoute) {
        val viewModel = koinViewModel<TasksListViewModel>()
        val uiState by viewModel.uiState
            .collectAsState(TasksListUiState())
        TasksListScreen(
            uiState = uiState,
            onNewTaskClick = onNavigateToNewTaskForm,
            onTaskClick = onNavigateToEditTaskForm
        )
    }
}

