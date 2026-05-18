package com.sante.priceindex.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sante.priceindex.R
import com.sante.priceindex.Vegetable
import com.sante.priceindex.databinding.ItemVegetableBinding

class VegetableAdapter(private var list: List<Vegetable>) :
    RecyclerView.Adapter<VegetableAdapter.VH>() {

    inner class VH(val binding: ItemVegetableBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemVegetableBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val v = list[position]
        val b = holder.binding
        val ctx = b.root.context

        b.tvEmoji.text   = v.emoji
        b.tvName.text    = v.name
        b.tvKannada.text = v.kannada
        b.tvMandi.text   = "Mandi: ₹${v.mandiPrice}/kg"
        b.tvRRP.text     = "₹${v.calcRRP()}/kg"

        val (trendText, trendColor) = when (v.trend) {
            Vegetable.Trend.UP     -> "↑ Rising"  to R.color.green
            Vegetable.Trend.DOWN   -> "↓ Falling" to R.color.red
            Vegetable.Trend.STABLE -> "= Stable"  to R.color.amber
        }
        b.tvTrend.text = trendText
        b.tvTrend.setTextColor(ContextCompat.getColor(ctx, trendColor))
    }

    fun updateList(newList: List<Vegetable>) {
        list = newList
        notifyDataSetChanged()
    }
}
