package com.example.todo

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todo.adapter.TodoAdapter
import com.example.todo.data.Todo
import com.example.todo.databinding.ActivityMainBinding
import com.example.todo.viewmodel.TodoViewModel

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var todoViewModel: TodoViewModel
    private lateinit var todoAdapter: TodoAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        setupViewModel()
        setupRecyclerView()
        setupClickListeners()
        observeTodos()
    }
    
    private fun setupViewModel() {
        todoViewModel = ViewModelProvider(this)[TodoViewModel::class.java]
    }
    
    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            onTodoClick = { todo -> showEditTodoDialog(todo) },
            onDeleteClick = { todo -> showDeleteConfirmationDialog(todo) },
            onToggleComplete = { todo, isCompleted -> 
                todoViewModel.toggleTodoCompletion(todo.id, isCompleted)
            }
        )
        
        binding.recyclerViewTodos.apply {
            adapter = todoAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonAdd.setOnClickListener {
            addTodo()
        }
    }
    
    private fun observeTodos() {
        todoViewModel.allTodos.observe(this) { todos ->
            todoAdapter.submitList(todos)
            
            // Show/hide empty state
            if (todos.isEmpty()) {
                binding.textViewEmptyState.visibility = View.VISIBLE
                binding.recyclerViewTodos.visibility = View.GONE
            } else {
                binding.textViewEmptyState.visibility = View.GONE
                binding.recyclerViewTodos.visibility = View.VISIBLE
            }
        }
    }
    
    private fun addTodo() {
        val title = binding.editTextTitle.text.toString().trim()
        val description = binding.editTextDescription.text.toString().trim()
        
        if (title.isEmpty()) {
            binding.textInputLayoutTitle.error = "Title is required"
            return
        }
        
        binding.textInputLayoutTitle.error = null
        
        val todo = Todo(
            title = title,
            description = description
        )
        
        todoViewModel.insertTodo(todo)
        
        // Clear input fields
        binding.editTextTitle.text?.clear()
        binding.editTextDescription.text?.clear()
        
        Toast.makeText(this, "Todo added successfully!", Toast.LENGTH_SHORT).show()
    }
    
    private fun showEditTodoDialog(todo: Todo) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_todo, null)
        val editTextTitle = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.editTextDialogTitle)
        val editTextDescription = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.editTextDialogDescription)
        
        editTextTitle.setText(todo.title)
        editTextDescription.setText(todo.description)
        
        AlertDialog.Builder(this)
            .setTitle("Edit Todo")
            .setView(dialogView)
            .setPositiveButton("Update") { _, _ ->
                val newTitle = editTextTitle.text.toString().trim()
                val newDescription = editTextDescription.text.toString().trim()
                
                if (newTitle.isNotEmpty()) {
                    val updatedTodo = todo.copy(
                        title = newTitle,
                        description = newDescription,
                        updatedAt = System.currentTimeMillis()
                    )
                    todoViewModel.updateTodo(updatedTodo)
                    Toast.makeText(this, "Todo updated successfully!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun showDeleteConfirmationDialog(todo: Todo) {
        AlertDialog.Builder(this)
            .setTitle("Delete Todo")
            .setMessage("Are you sure you want to delete \"${todo.title}\"?")
            .setPositiveButton("Delete") { _, _ ->
                todoViewModel.deleteTodo(todo)
                Toast.makeText(this, "Todo deleted successfully!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}