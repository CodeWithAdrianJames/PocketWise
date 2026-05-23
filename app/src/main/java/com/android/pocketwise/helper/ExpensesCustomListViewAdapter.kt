package com.android.pocketwise.helper

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.customapplication.R
import com.android.pocketwise.data.models.Expense

class ExpensesCustomListViewAdapter(
    private val expenseList: MutableList<Expense>,
    val onClick: (Expense) -> Unit,
    val onLongClick: (Expense) -> Unit,
    val onImageClick: (Expense) -> Unit,
    val onItemClick: (Expense) -> Unit
) : RecyclerView.Adapter<ExpensesCustomListViewAdapter.ExpenseViewHolder>() {

    class ExpenseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val categoryIcon: ImageView = view.findViewById(R.id.imageview_category_icon)
        val textCategory: TextView  = view.findViewById(R.id.textview_category)
        val textNote: TextView      = view.findViewById(R.id.textview_note)
        val textAmount: TextView    = view.findViewById(R.id.textview_amount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.expenses_item_custom_list_view, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expenseList[position]

        holder.categoryIcon.setImageResource(expense.photoRes)
        holder.textCategory.text = expense.category
        holder.textNote.text = expense.note
        holder.textAmount.text = "-₱${"%.2f".format(expense.amount)}"

        holder.categoryIcon.setOnClickListener {
            onImageClick(expense)
        }

        holder.itemView.setOnClickListener {
            onItemClick(expense)
            onClick(expense)
        }

        holder.itemView.setOnLongClickListener {
            onLongClick(expense)
            true
        }
    }

    override fun getItemCount(): Int = expenseList.size


    fun addExpense(expense: Expense) {
        expenseList.add(0, expense)
        notifyItemInserted(0)
    }

    fun removeExpense(expense: Expense) {
        val position = expenseList.indexOf(expense)
        if (position != -1) {
            expenseList.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}