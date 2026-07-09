package com.example.sevendays.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sevendays.databinding.ItemExamBinding
import com.example.sevendays.model.ExamItem

class ExamsAdapter(private val onClick: (ExamItem) -> Unit) : RecyclerView.Adapter<ExamsAdapter.VH>() {
    private val items = mutableListOf<ExamItem>()

    fun submitList(list: List<ExamItem>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemExamBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val e = items[position]
        holder.bind(e)
        holder.itemView.setOnClickListener { onClick(e) }
    }

    override fun getItemCount(): Int = items.size

    class VH(private val b: ItemExamBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: ExamItem) {
            b.tvName.text = item.name
            b.tvTime.text = item.time
            b.tvScore.text = "${item.score}/${item.total}"
        }
    }
}
