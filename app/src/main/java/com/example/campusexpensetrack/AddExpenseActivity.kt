package com.example.campusexpensetrack
import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.campusexpensetrack.data.local.ExpenseEntity
import com.example.campusexpensetrack.databinding.ActivityAddExpenseBinding

class AddExpenseActivity : AppCompatActivity() {
    private lateinit var b: ActivityAddExpenseBinding
    private val vm: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityAddExpenseBinding.inflate(layoutInflater)
        setContentView(b.root)

        val cats = listOf("Education", "Food", "Transport", "Leisure")
        b.spCategory.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, cats)
        b.etDate.setText("2026-12-18")

        b.btnCancelExpense.setOnClickListener { finish() }
        b.btnSaveExpense.setOnClickListener {
            val title = b.etTitle.text.toString().trim()
            val amount = b.etAmount.text.toString().toDoubleOrNull()
            val date = b.etDate.text.toString().trim().ifEmpty { "2026-12-18" }
            val cat = b.spCategory.selectedItem.toString()

            if (title.isNotEmpty() && amount != null && amount > 0) {
                vm.insertExpense(ExpenseEntity(studentId = "2025621102", title = title, category = cat, amount = amount, date = date))
                Toast.makeText(this, "Expense Saved!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Enter valid title and amount", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
