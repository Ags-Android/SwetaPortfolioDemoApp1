package com.example.swetaportfoliodemoapp.presentation.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.swetaportfoliodemoapp.R
import com.example.swetaportfoliodemoapp.databinding.ItemHoldingBinding
import com.example.swetaportfoliodemoapp.domain.model.Holding
import com.example.swetaportfoliodemoapp.domain.model.HoldingUI

class HoldingsAdapter : RecyclerView.Adapter<HoldingsAdapter.ViewHolder>() {

    private val items = mutableListOf<HoldingUI>()

    fun updateData(newItems: List<HoldingUI>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged() // update data
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemHoldingBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    class ViewHolder(private val binding: ItemHoldingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: HoldingUI) {
            binding.holding = item
            binding.executePendingBindings()
        }
    }
}