package com.android.pocketwise.screens.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.android.customapplication.R
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class AddExpenseBottomSheet(
    private val onExpenseAdded: (amount: Double, category: String, note: String) -> Unit
) : BottomSheetDialogFragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.bottom_sheet_add_expense, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etAmount = view.findViewById<EditText>(R.id.etExpenseAmount)
        val spinnerCategory = view.findViewById<Spinner>(R.id.spinnerCategory)
        val etNote = view.findViewById<EditText>(R.id.etExpenseNote)
        val btnAdd = view.findViewById<Button>(R.id.btnAddExpense)
        val btnCancel = view.findViewById<TextView>(R.id.btnCancelExpense)

        val categories = listOf("Food", "Transport", "School", "Shopping", "Health", "Other")
        spinnerCategory.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        btnAdd.setOnClickListener {
            val amountText = etAmount.text.toString()
            val amount = amountText.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                requireContext().showToast("Enter a valid amount")
                return@setOnClickListener
            }
            val category = spinnerCategory.selectedItem.toString()
            val note = etNote.text.toString().trim()
            onExpenseAdded(amount, category, note)
            dismiss()
        }

        btnCancel.setOnClickListener { dismiss() }
    }
}

// Extension for non-Activity context
fun android.content.Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}