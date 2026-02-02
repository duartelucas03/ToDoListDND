package br.com.dnd.ToDoListLogin.ui.screens

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import br.com.dnd.ToDoListLogin.models.Task
import br.com.dnd.ToDoListLogin.ui.states.TasksListUiState
import br.com.dnd.ToDoListLogin.ui.theme.BlueBackgroundDark
import br.com.dnd.ToDoListLogin.ui.theme.MinhasTarefasTheme
import br.com.dnd.ToDoListLogin.ui.theme.Typography

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TasksListScreen(
    uiState: TasksListUiState,
    modifier: Modifier = Modifier,
    onNewTaskClick: () -> Unit = {},
    onTaskClick: (Task) -> Unit = {},
) {
    Column {
            TopAppBar(
                title = { },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary),
                actions = {
                    var isSearchTextFieldEnabled by remember {
                        mutableStateOf(false)
                    }
                    var text by remember {
                        mutableStateOf("")
                    }
                    AnimatedVisibility(visible = isSearchTextFieldEnabled) {
                        Icon(
                            Icons.Filled.Close,
                            contentDescription = "ícone para fechar campo de texto de busca",
                            Modifier
                                .clip(CircleShape)
                                .clickable {
                                    isSearchTextFieldEnabled = false
                                    text = ""
                                }
                                .padding(8.dp),
                        )
                    }

                    Text(
                        text = "Minhas tarefas",
                        Modifier
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(12.dp)
                            .fillMaxWidth(),
                        style = Typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )

                })
        Box(modifier) {
            ExtendedFloatingActionButton(
                onClick = onNewTaskClick,
                Modifier
                    .padding(16.dp)
                    .align(Alignment.BottomEnd)
                    .zIndex(1f),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add new task icon")
                    Text(text = "Nova tarefa")
                }
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)

            ) {
                items(uiState.tasks) { task ->
                    var showDescription by remember {
                        mutableStateOf(false)
                    }
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .combinedClickable(onClick = {
                                showDescription = !showDescription
                            }, onLongClick = {
                                onTaskClick(task)
                            })
                            .border(
                                border = BorderStroke(
                                    width = 1.dp, color = BlueBackgroundDark.copy(alpha = 0.9f)
                                ), shape = RoundedCornerShape(12.dp)
                            )
                            .padding(8.dp)
                    ) {
                        Box(
                            Modifier
                                .padding(
                                    vertical = 16.dp, horizontal = 8.dp
                                )
                                .size(30.dp)
                                .border(
                                    border = BorderStroke(2.dp, color = BlueBackgroundDark.copy(alpha = 0.9f)),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clip(shape = RoundedCornerShape(8.dp))
                                .clickable {
                                    Log.i("TasksListScreen", "$task")
                                    uiState.onTaskDoneChange(task)
                                }) {
                            if (task.isDone) {
                                Icon(
                                    Icons.Filled.Done,
                                    contentDescription = "Done icon",
                                    Modifier.size(100.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = task.title, style = TextStyle.Default.copy(
                                    fontSize = 24.sp, fontWeight = FontWeight.Bold
                                ), overflow = TextOverflow.Ellipsis, maxLines = 2
                            )
                            task.description?.let { description ->
                                AnimatedVisibility(
                                    visible = showDescription && description.isNotBlank()
                                ) {
                                    Text(
                                        text = description,
                                        style = TextStyle.Default.copy(fontSize = 24.sp),
                                        overflow = TextOverflow.Ellipsis,
                                        maxLines = 3
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TasksListScreenPreview() {
    MinhasTarefasTheme {
        TasksListScreen(
            uiState = TasksListUiState(
                tasks = listOf(
                    Task(
                        title = "Estudar Kotlin",
                        description = "Revisar conceitos de Jetpack Compose e Koin",
                        isDone = false,

                    ),
                    Task(
                        title = "Academia",
                        description = "Treino de pernas às 18h",
                        isDone = true,

                    ),
                    Task(
                        title = "Comprar café",
                        description = "Grãos torra média",
                        isDone = false,

                    ),
                    Task(
                        title = "Projeto X",
                        description = "Finalizar extração de dados com Python",
                        isDone = false,

                    )
                )
            )
        )
    }
}