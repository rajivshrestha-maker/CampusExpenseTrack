package com.example.campusexpensetrack
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.*
import com.example.campusexpensetrack.data.local.*
import com.example.campusexpensetrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var b: ActivityMainBinding
    private val vm: ExpenseViewModel by viewModels()
    private var budget = 500.0
    private var spent = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        vm.profile.observe(this) { p ->
            if (p == null) {
                vm.saveProfile(UserProfileEntity(1, "2025621102", "Rajib Shrestha", 500.0))
            } else {
                budget = p.monthlyBudget
                b.tvStudentName.text = p.fullName
                b.tvStudentId.text = "ID: ${p.studentId}  •  Room SQLite Active"
                updateNumbers()
            }
        }

        vm.allExpenses.observe(this) { list ->
            spent = list.sumOf { it.amount }
            updateNumbers()
            if (list.isEmpty()) {
                b.tvRecentPreview.text = "No expenses logged yet. Tap + Log Expense or Populate Demo Transactions."
            } else {
                val grouped = list.groupBy { it.category }
                    .map { (cat, items) -> String.format("• %s: $%.2f (%d items)", cat, items.sumOf { it.amount }, items.size) }
                    .joinToString("\n")
                b.tvRecentPreview.text = grouped
            }
        }

        b.btnEditBudget.setOnClickListener {
            val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(50, 20, 50, 10) }
            val etName = EditText(this).apply { hint = "Student Name (e.g., Rajib Shrestha)" }
            val etId = EditText(this).apply { hint = "Student ID (e.g., 2025621102)" }
            val etBud = EditText(this).apply { hint = "Monthly Allowance ($)"; inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL }
            listOf(etName, etId, etBud).forEach { box.addView(it) }
            AlertDialog.Builder(this).setTitle("Student Profile & Budget").setView(box)
                .setPositiveButton("Save") { _, _ ->
                    val name = etName.text.toString().ifBlank { "Rajib Shrestha" }
                    val id = etId.text.toString().ifBlank { "2025621102" }
                    val bud = etBud.text.toString().toDoubleOrNull() ?: budget
                    vm.saveProfile(UserProfileEntity(1, id, name, bud))
                }.setNegativeButton("Cancel", null).show()
        }

        b.btnAddExpense.setOnClickListener { startActivity(Intent(this, AddExpenseActivity::class.java)) }
        b.btnViewHistory.setOnClickListener { startActivity(Intent(this, HistoryActivity::class.java)) }
        b.btnLoadDemo.setOnClickListener {
            b.btnLoadDemo.isEnabled = false
            vm.insertExpense(ExpenseEntity(studentId = "2025621102", title = "Android Programming Book", category = "Education", amount = 45.50, date = "2026-12-15"))
            vm.insertExpense(ExpenseEntity(studentId = "2025621102", title = "Lunch at Cafeteria", category = "Food", amount = 12.00, date = "2026-12-16"))
            vm.insertExpense(ExpenseEntity(studentId = "2025621102", title = "Subway Transit Card", category = "Transport", amount = 20.00, date = "2026-12-17"))
            Toast.makeText(this, "Demo Transactions Added!", Toast.LENGTH_SHORT).show()
            b.btnLoadDemo.postDelayed({ b.btnLoadDemo.isEnabled = true }, 1000)
        }
    }

    private fun updateNumbers() {
        val pct = if (budget > 0) ((spent / budget) * 100).toInt().coerceIn(0, 100) else 0
        b.pbBudget.progress = pct
        b.tvRemainingTotal.text = String.format("$%.2f", budget - spent)
        b.tvBudgetTotal.text = String.format("Limit: $%.0f", budget)
        b.tvSpentTotal.text = String.format("Used: $%.2f (%d%%)", spent, pct)
    }
}
