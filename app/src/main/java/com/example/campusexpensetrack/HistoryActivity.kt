package com.example.campusexpensetrack
import android.os.Bundle
import android.text.*
import androidx.activity.viewModels
import androidx.appcompat.app.*
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campusexpensetrack.adapter.ExpenseAdapter
import com.example.campusexpensetrack.data.local.ExpenseEntity
import com.example.campusexpensetrack.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {
    private lateinit var b: ActivityHistoryBinding
    private val vm: ExpenseViewModel by viewModels()
    private var fullList: List<ExpenseEntity> = emptyList()
    private var catFilter = "All"
    private lateinit var adapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(b.root)

        adapter = ExpenseAdapter { item ->
            val msg = "Category: " + item.category + "\nAmount: $" + item.amount + "\nDate: " + item.date
            AlertDialog.Builder(this).setTitle(item.title)
                .setMessage(msg)
                .setNegativeButton("Delete Expense") { _, _ -> vm.deleteExpense(item) }
                .setNeutralButton("Close", null).show()
        }
        b.rvExpenses.layoutManager = LinearLayoutManager(this)
        b.rvExpenses.adapter = adapter

        vm.allExpenses.observe(this) { fullList = it; filter() }
        b.etSearchExpense.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = filter()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
        b.btnCatAll.setOnClickListener { catFilter = "All"; filter() }
        b.btnCatFood.setOnClickListener { catFilter = "Food"; filter() }
        b.btnCatTransport.setOnClickListener { catFilter = "Transport"; filter() }
        b.btnCatEdu.setOnClickListener { catFilter = "Education"; filter() }
        b.btnBackHistory.setOnClickListener { finish() }
    }

    private fun filter() {
        val q = b.etSearchExpense.text.toString().trim().lowercase()
        adapter.submitList(fullList.filter { e ->
            (catFilter == "All" || e.category.equals(catFilter, true)) &&
            (q.isEmpty() || e.title.lowercase().contains(q))
        })
    }
}
