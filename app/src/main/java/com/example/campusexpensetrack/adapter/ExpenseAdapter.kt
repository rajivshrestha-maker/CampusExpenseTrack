package com.example.campusexpensetrack.adapter
import android.view.*
import androidx.recyclerview.widget.*
import com.example.campusexpensetrack.data.local.ExpenseEntity
import com.example.campusexpensetrack.databinding.ItemExpenseBinding

class ExpenseAdapter(private val onClick: (ExpenseEntity) -> Unit) :
    ListAdapter<ExpenseEntity, ExpenseAdapter.VH>(Diff) {
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = VH(ItemExpenseBinding.inflate(LayoutInflater.from(p.context), p, false))
    override fun onBindViewHolder(h: VH, pos: Int) {
        val e = getItem(pos)
        h.b.tvExpenseTitle.text = e.title
        h.b.tvExpenseCategory.text = "${e.category}  •  ${e.date}"
        h.b.tvExpenseAmountDate.text = String.format("-$%.2f", e.amount)
        h.b.root.setOnClickListener { onClick(e) }
    }
    class VH(val b: ItemExpenseBinding) : RecyclerView.ViewHolder(b.root)
    companion object Diff : DiffUtil.ItemCallback<ExpenseEntity>() {
        override fun areItemsTheSame(a: ExpenseEntity, b: ExpenseEntity) = a.id == b.id
        override fun areContentsTheSame(a: ExpenseEntity, b: ExpenseEntity) = a == b
    }
}
