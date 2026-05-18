package com.sante.priceindex.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.sante.priceindex.R
import com.sante.priceindex.databinding.FragmentCalcBinding
import kotlin.math.min
import kotlin.math.roundToInt

class CalcFragment : Fragment() {

    private var _binding: FragmentCalcBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCalcBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.seekWaste.progress  = 10
        binding.seekMargin.progress = 20
        binding.tvWasteVal.text     = "10%"
        binding.tvMarginVal.text    = "20%"

        val textWatcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = calcProfit()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }
        binding.etWholesale.addTextChangedListener(textWatcher)
        binding.etTransport.addTextChangedListener(textWatcher)

        binding.seekWaste.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.tvWasteVal.text = "$progress%"
                calcProfit()
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        binding.seekMargin.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.tvMarginVal.text = "$progress%"
                calcProfit()
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })
    }

    private fun calcProfit() {
        val w       = binding.etWholesale.text.toString().toDoubleOrNull() ?: 0.0
        val t       = binding.etTransport.text.toString().toDoubleOrNull() ?: 0.0
        val wastePct = binding.seekWaste.progress.toDouble()
        val marginPct = binding.seekMargin.progress.toDouble()

        val wasteCost = w * wastePct / 100.0
        val adjusted  = w + t + wasteCost
        val sell      = (adjusted * (1 + marginPct / 100.0)).roundToInt()
        val profit    = (sell - adjusted).roundToInt()
        val profitPct = if (adjusted > 0) (profit / adjusted * 100).roundToInt() else 0

        binding.tvAdjusted.text = "₹%.2f".format(adjusted)
        binding.tvRRP.text      = "₹$sell"

        if (w > 0) {
            binding.tvProfit.text    = "₹$profit profit/kg ($profitPct%)"
            val color = when {
                profitPct >= 15 -> R.color.green
                profitPct >= 5  -> R.color.amber
                else            -> R.color.red
            }
            binding.tvProfit.setTextColor(ContextCompat.getColor(requireContext(), color))
            binding.profitBar.progress = min(100, profitPct)
        } else {
            binding.tvProfit.text = "Enter costs above"
            binding.tvProfit.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
            binding.profitBar.progress = 0
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
