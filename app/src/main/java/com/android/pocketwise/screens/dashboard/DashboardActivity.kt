package com.android.pocketwise.screens.dashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.customapplication.R
import com.android.pocketwise.data.local.PrefsManager
import com.android.pocketwise.data.models.Expense
import com.android.pocketwise.helper.ExpensesCustomListViewAdapter
import com.android.pocketwise.screens.addexpense.AddExpenseActivity
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.screens.profile.ProfileActivity

class DashboardActivity : Activity(), DashboardContract.View {

    // Dynamic list to hold the live data
    private val currentExpenses = mutableListOf<Expense>()
    private lateinit var adapter: ExpensesCustomListViewAdapter
    private lateinit var presenter: DashboardContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Initialize your PrefsManager and Presenter
        val prefsManager = PrefsManager(this)
        presenter = DashboardPresenter(this, prefsManager)

        // Initialize the adapter with the dynamic list
        adapter = ExpensesCustomListViewAdapter(
            currentExpenses,
            onClick = { expense ->
                Toast.makeText(this, "${expense.category} was clicked", Toast.LENGTH_LONG).show()
            },
            onLongClick = { expense ->
                adapter.removeExpense(expense)
                Toast.makeText(this, "${expense.category} was removed", Toast.LENGTH_SHORT).show()
            },
            onImageClick = { expense ->
                Toast.makeText(this, "Expense ${expense.category} image is selected", Toast.LENGTH_SHORT).show()
            },
            onItemClick = { expense ->
                Toast.makeText(this, "Expense ${expense.category} item is selected", Toast.LENGTH_SHORT).show()
            }
        )

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.rv_expenses)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Route clicks through the presenter
        // (Using View here handles both standard and Extended FABs safely)
        findViewById<View>(R.id.fabAddExpense).setOnClickListener {
            presenter.onAddExpenseClicked()
        }

        findViewById<FrameLayout>(R.id.btnProfile).setOnClickListener {
            presenter.onProfileClicked()
        }

        findViewById<TextView>(R.id.btnLogout).setOnClickListener {
            presenter.onLogoutClicked()
        }
    } // <-- This was likely the missing bracket causing your errors!

    override fun onResume() {
        super.onResume()
        // Pull fresh data every time the screen becomes visible
        presenter.loadDashboardData()
    }

    // =========================================================================
    // NAVIGATION METHODS
    // =========================================================================

    override fun navigateToAddExpense() {
        startActivity(Intent(this, AddExpenseActivity::class.java))
    }

    override fun navigateToProfileScreen() {
        startActivity(Intent(this, ProfileActivity::class.java))
    }

    override fun navigateToLoginScreen() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    // =========================================================================
    // UI UPDATE METHODS (Fully wired to your modern UI)
    // =========================================================================

    override fun showExpenseList(expenses: List<Expense>) {
        currentExpenses.clear()
        currentExpenses.addAll(expenses)
        adapter.notifyDataSetChanged()
    }

    override fun showRemainingBudget(remaining: Double) {
        findViewById<TextView>(R.id.tvRemainingAmount)?.text = String.format("₱%.2f", remaining)
    }

    override fun showTotalBudget(total: Double) {
        findViewById<TextView>(R.id.tvTotalBudget)?.text = String.format("Total: ₱%.2f", total)
    }

    override fun showSpentAmount(spent: Double) {
        findViewById<TextView>(R.id.tvSpentLabel)?.text = String.format("Spent: ₱%.2f", spent)
    }

    override fun showUserName(name: String) {
        findViewById<TextView>(R.id.tvUserName)?.text = name
    }

    override fun showGreeting(greeting: String) {
        findViewById<TextView>(R.id.tvGreeting)?.text = greeting
    }

    override fun updateProgressBar(percent: Int) {
        findViewById<ProgressBar>(R.id.pbRemaining)?.progress = percent
        findViewById<TextView>(R.id.tvPercentLabel)?.text = "$percent%"
    }

    override fun showTodaySpent(amount: Double) {
        findViewById<TextView>(R.id.tvTodaySpent)?.text = String.format("₱%.2f", amount)
    }

    override fun showExpenseCount(count: Int) {
        findViewById<TextView>(R.id.tvExpenseCount)?.text = count.toString()
    }

    override fun showAlertBanner(message: String) {
        val bannerLayout = findViewById<LinearLayout>(R.id.alertBanner)
        val bannerText = findViewById<TextView>(R.id.tvAlertMessage)

        bannerText?.text = message
        bannerLayout?.visibility = View.VISIBLE
    }

    override fun hideAlertBanner() {
        findViewById<LinearLayout>(R.id.alertBanner)?.visibility = View.GONE
    }
}