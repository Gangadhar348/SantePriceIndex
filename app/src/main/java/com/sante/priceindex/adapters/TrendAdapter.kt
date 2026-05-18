package com.sante.priceindex.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.sante.priceindex.R
import com.sante.priceindex.Vegetable
import com.sante.priceindex.databinding.ItemTrendBinding
import kotlin.random.Random

class TrendAdapter(private val list: List<Vegetable>) :
    RecyclerView.Adapter<TrendAdapter.VH>() {

    inner class VH(val binding: ItemTrendBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemTrendBinding.inflate(LayoutInflater.from(parent.context), parent, false)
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
        b.tvSeason.text  = v.season
        b.tvInsight.text = v.insight

        val (badgeText, badgeBg, lineColor) = when (v.trend) {
            Vegetable.Trend.UP     -> Triple("↑ Rising",  R.color.badge_up_bg,     R.color.green)
            Vegetable.Trend.DOWN   -> Triple("↓ Falling", R.color.badge_down_bg,   R.color.red)
            Vegetable.Trend.STABLE -> Triple("= Stable",  R.color.badge_stable_bg, R.color.amber)
        }

        b.tvBadge.text = badgeText
        b.tvBadge.backgroundTintList = ContextCompat.getColorStateList(ctx, badgeBg)
        b.tvBadge.setTextColor(ContextCompat.getColor(ctx, when (v.trend) {
            Vegetable.Trend.UP     -> R.color.green
            Vegetable.Trend.DOWN   -> R.color.red
            Vegetable.Trend.STABLE -> R.color.amber
        }))

        // Build mini sparkline chart
        val rng = Random(v.id.hashCode().toLong())
        val entries = ArrayList<Entry>()
        var y = v.mandiPrice.toFloat()
        val dir = when (v.trend) { Vegetable.Trend.UP -> 1f; Vegetable.Trend.DOWN -> -1f; else -> 0f }
        for (i in 0..9) {
            y = (y + dir * 1.2f + (rng.nextFloat() - 0.5f) * 3f).coerceAtLeast(1f)
            entries.add(Entry(i.toFloat(), y))
        }

        val dataSet = LineDataSet(entries, "").apply {
            color = ContextCompat.getColor(ctx, lineColor)
            lineWidth = 2.5f
            setDrawCircles(false)
            setDrawValues(false)
            mode = LineDataSet.Mode.CUBIC_BEZIER
            setDrawFilled(true)
            fillAlpha = 20
            fillColor = ContextCompat.getColor(ctx, lineColor)
        }

        b.miniChart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false
            axisLeft.isEnabled = false
            axisRight.isEnabled = false
            xAxis.isEnabled = false
            setTouchEnabled(false)
            setDrawBorders(false)
            setBackgroundColor(ContextCompat.getColor(ctx, R.color.surface2))
            invalidate()
        }
    }
}
