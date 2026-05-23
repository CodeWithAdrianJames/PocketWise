package com.android.pocketwise.screens.budgetsetup

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.dashboard.DashboardActivity
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class BudgetSetupActivity : Activity(), BudgetSetupContract.View {

    private lateinit var presenter: BudgetSetupContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_budget_setup)

        val app = application as PocketWise
        presenter = BudgetSetupPresenter(this, app.prefsManager)

        // Preset chips
        val chipIds = mapOf(
            R.id.chip200  to 200.0,
            R.id.chip500  to 500.0,
            R.id.chip1000 to 1000.0
        )
        chipIds.forEach { (id, amount) ->
            findViewById<TextView>(id).setOnClickListener {
                (findViewById<android.widget.EditText>(R.id.etWeeklyBudget))
                    .setText(amount.toString())
            }
        }

        findViewById<android.widget.Button>(R.id.btnSaveBudget).setOnClickListener {
            presenter.onSaveBudget(getEditTextValue(R.id.etWeeklyBudget))
        }
    }

    override fun showError(message: String) = showToast(message)

    override fun navigateToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }
}