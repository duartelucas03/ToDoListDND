package br.com.dnd.ToDoListLogin.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import br.com.dnd.ToDoListLogin.ui.states.TaskFormUiState
import br.com.dnd.ToDoListLogin.ui.theme.MinhasTarefasTheme
import br.com.dnd.ToDoListLogin.ui.theme.RedError
import br.com.dnd.ToDoListLogin.ui.theme.BlueBackgroundDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskFormScreen(
    uiState: TaskFormUiState,
    modifier: Modifier = Modifier,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    val isTitleValid = uiState.title.isNotBlank()
    val title = uiState.title
    val description = uiState.description
    
    Box(modifier = modifier.fillMaxSize()) {
        Column {

            TopAppBar(
                title = {
                    Text(
                        text = uiState.topAppBarTitle,
                        fontSize = 20.sp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )

            Spacer(modifier = Modifier.size(18.dp))

            val titleFontStyle = TextStyle.Default.copy(fontSize = 24.sp)
            val descriptionFontStyle = TextStyle.Default.copy(fontSize = 18.sp)

            BasicTextField(
                value = title,
                onValueChange = uiState.onTitleChange,
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                decorationBox = { innerTextField ->
                    if (title.isEmpty()) {
                        Text(
                            text = "Título",
                            style = titleFontStyle.copy(color = BlueBackgroundDark.copy(alpha = 0.7f)),
                        )
                    }
                    innerTextField()
                },
                textStyle = titleFontStyle,
            )

            /** Gemini - início
             * Prompt: crie um campo que apareça para alertar que o título não pode ficar vazio.
             *
             */

            AnimatedVisibility(visible = title.isBlank()) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "O título não pode estar vazio.",
                        Modifier.padding(16.dp).fillMaxWidth(),
                        color = RedError,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            /** Gemini - final */

            Spacer(modifier = Modifier.size(16.dp))

            BasicTextField(
                value = description,
                onValueChange = uiState.onDescriptionChange,
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                decorationBox = { innerTextField ->
                    if (description.isEmpty()) {
                        Text(
                            text = "Descrição",
                            style = descriptionFontStyle.copy(color = BlueBackgroundDark.copy(alpha = 0.7f))
                        )
                    }
                    innerTextField()
                },
                textStyle = descriptionFontStyle
            )

        }


        if (uiState.isDeleteEnabled) {
            ExtendedFloatingActionButton(
                onClick = onDeleteClick,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .zIndex(1f),
                containerColor = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                icon = {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Deletar tarefa"
                    )
                },
                text = { Text(text = "Excluir") },
            )
        }


        ExtendedFloatingActionButton(
            onClick = {
                if (isTitleValid) {
                    onSaveClick()
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .zIndex(1f),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            icon = { Icon(Icons.Filled.Done, contentDescription = null) },
            text = { Text(text = "Salvar") },
        )
    }
}


@Preview(showBackground = true)
@Composable
fun TaskFormScreenPreview() {
    MinhasTarefasTheme {
        TaskFormScreen(
            uiState = TaskFormUiState(
                topAppBarTitle = "Criando tarefa"
            ),
            onSaveClick = {},
            onDeleteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TaskFormScreenWithEditModePreview() {
    MinhasTarefasTheme {
        TaskFormScreen(
            uiState = TaskFormUiState(
                topAppBarTitle = "Editando tarefa",
                isDeleteEnabled = true
            ),
            onSaveClick = {},
            onDeleteClick = {},
        )
    }
}