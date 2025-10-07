package com.example.todo.repository

import androidx.lifecycle.LiveData
import com.example.todo.data.Todo
import com.example.todo.data.TodoDao

class TodoRepository(private val todoDao: TodoDao) {
    
    fun getAllTodos(): LiveData<List<Todo>> = todoDao.getAllTodos()
    
    suspend fun getTodoById(id: Long): Todo? = todoDao.getTodoById(id)
    
    suspend fun insertTodo(todo: Todo): Long = todoDao.insertTodo(todo)
    
    suspend fun updateTodo(todo: Todo) = todoDao.updateTodo(todo)
    
    suspend fun deleteTodo(todo: Todo) = todoDao.deleteTodo(todo)
    
    suspend fun deleteTodoById(id: Long) = todoDao.deleteTodoById(id)
    
    suspend fun updateTodoCompletion(id: Long, isCompleted: Boolean) = 
        todoDao.updateTodoCompletion(id, isCompleted)
}
