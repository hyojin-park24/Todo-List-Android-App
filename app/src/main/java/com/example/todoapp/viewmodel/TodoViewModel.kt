package com.example.todoapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.AppDatabase
import com.example.todoapp.data.Todo
import com.example.todoapp.repository.TodoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).todoDao()
    private val repo = TodoRepository(dao)

    private val _searchQuery = MutableStateFlow("")
    private val _hideCompleted = MutableStateFlow(false)

    val searchQuery = _searchQuery.asStateFlow()
    val hideCompleted = _hideCompleted.asStateFlow()

    val todos = repo.todos

    fun addTodo(title: String) {
        viewModelScope.launch {
            repo.add(Todo(title = title))
        }
    }

    fun updateTodo(todo: Todo, newTitle: String) {
        viewModelScope.launch {
            repo.update(todo.copy(title = newTitle))
        }
    }

    fun toggleDone(todo: Todo) {
        viewModelScope.launch {
            repo.update(todo.copy(isDone = !todo.isDone))
        }
    }

    fun delete(todo: Todo) {
        viewModelScope.launch {
            repo.delete(todo)
        }
    }

    fun updateSearchQuery(q: String) {
        _searchQuery.value = q
    }

    fun toggleHideCompleted() {
        _hideCompleted.value = !_hideCompleted.value
    }

    val filteredTodos = combine(todos, searchQuery, hideCompleted) { list, query, hide ->
        var result = list

        if (query.isNotBlank())
            result = result.filter { it.title.contains(query, ignoreCase = true) }

        if (hide)
            result = result.filter { !it.isDone }

        result
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}