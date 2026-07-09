package com.example.sevendays.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sevendays.databinding.ItemIconBinding

class SimpleIconAdapter(private val items: List<String>) : RecyclerView.Adapter<SimpleIconAdapter.VH>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemIconBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class VH(private val b: ItemIconBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(text: String) {
            b.tvLabel.text = text
        }
    }
}
