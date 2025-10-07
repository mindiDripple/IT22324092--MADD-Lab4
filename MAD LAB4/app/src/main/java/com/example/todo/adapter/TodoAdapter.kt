package com.example.todo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.data.Todo
import com.example.todo.databinding.ItemTodoBinding
import java.text.SimpleDateFormat
import java.util.*

class TodoAdapter(
    private val onTodoClick: (Todo) -> Unit,
    private val onDeleteClick: (Todo) -> Unit,
    private val onToggleComplete: (Todo, Boolean) -> Unit
) : ListAdapter<Todo, TodoAdapter.TodoViewHolder>(TodoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TodoViewHolder(private val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: Todo) {
            binding.apply {
                textViewTitle.text = todo.title
                textViewDescription.text = todo.description
                checkBoxCompleted.isChecked = todo.isCompleted
                
                // Format and display creation date
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                textViewDate.text = dateFormat.format(Date(todo.createdAt))
                
                // Set strikethrough effect for completed todos
                if (todo.isCompleted) {
                    textViewTitle.paintFlags = textViewTitle.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                    textViewDescription.paintFlags = textViewDescription.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
                } else {
                    textViewTitle.paintFlags = textViewTitle.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
                    textViewDescription.paintFlags = textViewDescription.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
                }
                
                // Set click listeners
                root.setOnClickListener { onTodoClick(todo) }
                buttonDelete.setOnClickListener { onDeleteClick(todo) }
                checkBoxCompleted.setOnCheckedChangeListener { _, isChecked ->
                    onToggleComplete(todo, isChecked)
                }
            }
        }
    }

    class TodoDiffCallback : DiffUtil.ItemCallback<Todo>() {
        override fun areItemsTheSame(oldItem: Todo, newItem: Todo): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Todo, newItem: Todo): Boolean {
            return oldItem == newItem
        }
    }
}
