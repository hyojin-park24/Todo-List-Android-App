package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.Todo
import com.example.todoapp.ui.components.TodoItemRow
import com.example.todoapp.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: TodoViewModel) {

    val todos by viewModel.filteredTodos.collectAsState()

    var newTodoText by remember { mutableStateOf("") }

    var showEditDialog by remember { mutableStateOf(false) }
    var editingTodo by remember { mutableStateOf<Todo?>(null) }
    var editingText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("할 일 관리") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // 🔍 검색
            TextField(
                value = viewModel.searchQuery.collectAsState().value,
                onValueChange = { viewModel.updateSearchQuery(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("검색…") }
            )

            Spacer(Modifier.height(8.dp))

            // 👁 완료 숨기기 토글
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("완료 숨기기", style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.width(8.dp))
                Switch(
                    checked = viewModel.hideCompleted.collectAsState().value,
                    onCheckedChange = { viewModel.toggleHideCompleted() }
                )
            }

            Spacer(Modifier.height(16.dp))

            // ➕ 새로운 할 일 입력
            TextField(
                value = newTodoText,
                onValueChange = { newTodoText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("할 일을 입력하세요…") }
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (newTodoText.isNotBlank()) {
                        viewModel.addTodo(newTodoText)
                        newTodoText = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("추가")
            }

            Spacer(Modifier.height(16.dp))

            // 📋 Todo 리스트
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                contentPadding = PaddingValues(bottom = 120.dp)
            ) {
                items(todos) { todo ->

                    TodoItemRow(
                        todo = todo,
                        onToggleDone = { viewModel.toggleDone(todo) },
                        onDelete = { viewModel.delete(todo) },
                        onEdit = {
                            editingTodo = todo
                            editingText = todo.title
                            showEditDialog = true
                        }
                    )

                    HorizontalDivider()
                }
            }
        }
    }

    // ✏️ 수정 Dialog
    if (showEditDialog && editingTodo != null) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    editingTodo?.let { todo ->
                        if (editingText.isNotBlank()) {
                            viewModel.updateTodo(todo, editingText)
                        }
                    }
                    showEditDialog = false
                }) { Text("수정") }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("취소")
                }
            },
            title = { Text("할 일 수정") },
            text = {
                TextField(
                    value = editingText,
                    onValueChange = { editingText = it },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        )
    }
}