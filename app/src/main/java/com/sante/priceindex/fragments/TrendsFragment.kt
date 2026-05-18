package com.sante.priceindex.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.sante.priceindex.Vegetable
import com.sante.priceindex.adapters.TrendAdapter
import com.sante.priceindex.databinding.FragmentTrendsBinding

class TrendsFragment : Fragment() {

    private var _binding: FragmentTrendsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTrendsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerTrends.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerTrends.adapter = TrendAdapter(Vegetable.ALL)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
