package com.android.pocketwise.screens.addexpense

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class AddExpenseActivity : Activity(), AddExpenseContract.View {

    private lateinit var presenter: AddExpenseContract.Presenter
    private var selectedCategory: String = ""

    private val categoryViews = mutableMapOf<String, LinearLayout>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val app = application as PocketWise
        presenter = AddExpensePresenter(this, app.prefsManager)

        setupCategorySelection()

        findViewById<android.widget.Button>(R.id.btnSaveExpense).setOnClickListener {
            presenter.onSaveExpense(
                amountText = getEditTextValue(R.id.etAmount),
                category   = selectedCategory,
                note       = getEditTextValue(R.id.etNote)
            )
        }

        // btnClose is now a FrameLayout — use findViewById<View> or FrameLayout
        findViewById<android.widget.FrameLayout>(R.id.btnClose).setOnClickListener {
            finish()
        }
    }

    private fun setupCategorySelection() {
        val categories = listOf("Food", "Transport", "School", "Shopping", "Health", "Other")
        val idMap = mapOf(
            "Food"      to R.id.catFood,
            "Transport" to R.id.catTransport,
            "School"    to R.id.catSchool,
            "Shopping"  to R.id.catShopping,
            "Health"    to R.id.catHealth,
            "Other"     to R.id.catOther
        )

        categories.forEach { cat ->
            val view = findViewById<LinearLayout>(idMap[cat]!!)
            categoryViews[cat] = view
            view.setOnClickListener { selectCategory(cat) }
        }

        // Default selection
        selectCategory("Food")
    }

    private fun selectCategory(category: String) {
        selectedCategory = category

        categoryViews.forEach { (cat, view) ->
            val isSelected = cat == category

            // Swap background drawable
            view.setBackgroundResource(
                if (isSelected) R.drawable.category_chip_selected
                else R.drawable.category_chip_unselected
            )

            // child 0 = emoji TextView, child 1 = label TextView
            val label = view.getChildAt(1) as? TextView
            label?.setTextColor(
                // #111111 on lime, #8A8A8E on unselected — matches app color scheme
                if (isSelected) Color.parseColor("#111111")
                else Color.parseColor("#8A8A8E")
            )
        }
    }

    // ─── Contract ─────────────────────────────────────────────────────────────

    override fun showError(message: String) = showToast(message)

    override fun onExpenseSaved() {
        showToast("Expense saved!")
        setResult(RESULT_OK)
        finish()
    }
}