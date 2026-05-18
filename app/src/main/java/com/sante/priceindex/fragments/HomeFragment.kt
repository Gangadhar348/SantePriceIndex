package com.sante.priceindex.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.sante.priceindex.MainActivity
import com.sante.priceindex.R
import com.sante.priceindex.Vegetable
import com.sante.priceindex.databinding.FragmentHomeBinding
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val fmt = SimpleDateFormat("EEEE, d MMMM yyyy", Locale("en", "IN"))
        binding.tvDate.text = fmt.format(Date())

        val rising  = Vegetable.ALL.count { it.trend == Vegetable.Trend.UP }
        val falling = Vegetable.ALL.count { it.trend == Vegetable.Trend.DOWN }
        val stable  = Vegetable.ALL.count { it.trend == Vegetable.Trend.STABLE }

        binding.tvRising.text  = rising.toString()
        binding.tvFalling.text = falling.toString()
        binding.tvStable.text  = stable.toString()

        binding.cardPrices.setOnClickListener {
            (requireActivity() as MainActivity).navigateTo(R.id.nav_prices)
        }
        binding.cardCalc.setOnClickListener {
            (requireActivity() as MainActivity).navigateTo(R.id.nav_calc)
        }
        binding.cardTrends.setOnClickListener {
            (requireActivity() as MainActivity).navigateTo(R.id.nav_trends)
        }
        binding.cardLearn.setOnClickListener {
            (requireActivity() as MainActivity).navigateTo(R.id.nav_learn)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
