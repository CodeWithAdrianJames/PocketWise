package com.android.pocketwise.screens.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.android.customapplication.R
import com.android.pocketwise.data.local.entities.ExpenseEntity
import java.text.SimpleDateFormat
import java.util.*

class ExpenseAdapter(
    private val onDeleteClick: (ExpenseEntity) -> Unit
) : ListAdapter<ExpenseEntity, ExpenseAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategory: TextView = itemView.findViewById(R.id.tvExpenseCategory)
        val tvNote: TextView = itemView.findViewById(R.id.tvExpenseNote)
        val tvAmount: TextView = itemView.findViewById(R.id.tvExpenseAmount)
        val tvTime: TextView = itemView.findViewById(R.id.tvExpenseTime)

        fun bind(expense: ExpenseEntity) {
            tvCategory.text = categoryEmoji(expense.category) + " " + expense.category
            tvNote.text = expense.note.ifBlank { "" }
            tvNote.visibility = if (expense.note.isBlank()) View.GONE else View.VISIBLE
            tvAmount.text = "-₱${"%.2f".format(expense.amount)}"
            tvTime.text = SimpleDateFormat("MMM d, h:mm a", Locale.getDefault())
                .format(Date(expense.timestamp))
            itemView.setOnLongClickListener {
                onDeleteClick(expense)
                true
            }
        }

        private fun categoryEmoji(category: String) = when (category.uppercase()) {
            "FOOD" -> "🍱"
            "TRANSPORT" -> "🚌"
            "SCHOOL" -> "🏫"
            "SHOPPING" -> "🛍️"
            "HEALTH" -> "💊"
            else -> "💸"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<ExpenseEntity>() {
        override fun areItemsTheSame(a: ExpenseEntity, b: ExpenseEntity) = a.id == b.id
        override fun areContentsTheSame(a: ExpenseEntity, b: ExpenseEntity) = a == b
    }
}