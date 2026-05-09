package com.android.pocketwise.screens.login.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.dashboard.AddExpenseBottomSheet
import com.android.pocketwise.screens.dashboard.DashboardViewModel
import com.android.pocketwise.screens.dashboard.DashboardViewModelFactory
import com.android.pocketwise.screens.dashboard.ExpenseAdapter
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.screens.login.profile.ProfileActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DashboardActivity : AppCompatActivity() {

    private val viewModel: DashboardViewModel by viewModels {
        val app = application as PocketWise
        DashboardViewModelFactory(app.sessionManager.getUserId(), app.userRepository, app.expenseRepository)
    }

    private lateinit var tvRemainingAmount: TextView
    private lateinit var tvTotalBudget: TextView
    private lateinit var tvTotalSpent: TextView
    private lateinit var pbRemaining: ProgressBar
    private lateinit var tvAlertBanner: TextView
    private lateinit var rvExpenses: RecyclerView
    private lateinit var tvEmptyState: TextView
    private lateinit var expenseAdapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvRemainingAmount = findViewById(R.id.tvRemainingAmount)
        tvTotalBudget = findViewById(R.id.tvTotalBudget)
        tvTotalSpent = findViewById(R.id.tvTotalSpent)
        pbRemaining = findViewById(R.id.pbRemaining)
        tvAlertBanner = findViewById(R.id.tvAlertBanner)
        rvExpenses = findViewById(R.id.rvExpenses)
        tvEmptyState = findViewById(R.id.tvEmptyState)

        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshUser()
    }

    private fun setupRecyclerView() {
        expenseAdapter = ExpenseAdapter { expense ->
            AlertDialog.Builder(this)
                .setTitle("Delete Expense")
                .setMessage("Remove ₱${"%.2f".format(expense.amount)} (${expense.category})?")
                .setPositiveButton("Delete") { _, _ -> viewModel.deleteExpense(expense) }
                .setNegativeButton("Cancel", null)
                .show()
        }
        rvExpenses.layoutManager = LinearLayoutManager(this)
        rvExpenses.adapter = expenseAdapter
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        findViewById<TextView>(R.id.btnLogout).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout") { _, _ ->
                    (application as PocketWise).sessionManager.clearSession()
                    startActivity(Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    })
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
        findViewById<FloatingActionButton>(R.id.fabAddExpense).setOnClickListener {
            AddExpenseBottomSheet { amount, category, note ->
                viewModel.addExpense(amount, category, note)
            }.show(supportFragmentManager, "AddExpense")
        }
    }

    private fun observeViewModel() {
        viewModel.user.observe(this) { user ->
            tvTotalBudget.text = "Weekly Budget: ₱${"%.2f".format(user?.weeklyBudget ?: 0.0)}"
        }

        viewModel.remaining.observe(this) { remaining ->
            tvRemainingAmount.text = "₱${"%.2f".format(remaining)}"
        }

        viewModel.weeklyTotal.observe(this) { total ->
            tvTotalSpent.text = "Spent: ₱${"%.2f".format(total)}"
            val budget = viewModel.user.value?.weeklyBudget ?: 0.0
            if (budget > 0) {
                pbRemaining.max = budget.toInt()
                pbRemaining.progress = total.toInt()
            }
        }

        viewModel.weeklyExpenses.observe(this) { expenses ->
            expenseAdapter.submitList(expenses)
            tvEmptyState.visibility = if (expenses.isEmpty()) View.VISIBLE else View.GONE
            rvExpenses.visibility = if (expenses.isEmpty()) View.GONE else View.VISIBLE
        }

        viewModel.shouldShowAlert.observe(this) { shouldAlert ->
            tvAlertBanner.visibility = if (shouldAlert) View.VISIBLE else View.GONE
        }
    }
}