package com.example.todo.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.todo.data.Todo
import com.example.todo.data.TodoDatabase
import com.example.todo.repository.TodoRepository
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: TodoRepository
    val allTodos: LiveData<List<Todo>>
    
    init {
        val todoDao = TodoDatabase.getDatabase(application).todoDao()
        repository = TodoRepository(todoDao)
        allTodos = repository.getAllTodos()
    }
    
    fun insertTodo(todo: Todo) = viewModelScope.launch {
        repository.insertTodo(todo)
    }
    
    fun updateTodo(todo: Todo) = viewModelScope.launch {
        repository.updateTodo(todo)
    }
    
    fun deleteTodo(todo: Todo) = viewModelScope.launch {
        repository.deleteTodo(todo)
    }
    
    fun deleteTodoById(id: Long) = viewModelScope.launch {
        repository.deleteTodoById(id)
    }
    
    fun toggleTodoCompletion(id: Long, isCompleted: Boolean) = viewModelScope.launch {
        repository.updateTodoCompletion(id, isCompleted)
    }
}
