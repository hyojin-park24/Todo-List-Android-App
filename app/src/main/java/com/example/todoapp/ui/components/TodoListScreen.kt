package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.viewmodel.TodoViewModel
import com.example.todoapp.ui.components.TodoItemRow
import com.example.todoapp.data.Todo

@Composable
fun TodoListScreen(
    viewModel: TodoViewModel = viewModel()
) {
    val todos by viewModel.filteredTodos.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(todos) { todo ->

            TodoItemRow(
                todo = todo,
                onToggleDone = { viewModel.toggleDone(todo) },
                onDelete = { viewModel.delete(todo) },
                onEdit = {
                    // TodoListScreen에서는 수정 Dialog 없음 → MainScreen 전용
                }
            )
        }
    }
}