package com.sante.priceindex.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.sante.priceindex.Vegetable
import com.sante.priceindex.adapters.VegetableAdapter
import com.sante.priceindex.databinding.FragmentMandiBinding

class MandiFragment : Fragment() {

    private var _binding: FragmentMandiBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: VegetableAdapter
    private var filterMode: Vegetable.Trend? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMandiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = VegetableAdapter(Vegetable.ALL)
        binding.recyclerMandi.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerMandi.adapter = adapter

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = applyFilter(s?.toString() ?: "")
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        binding.chipAll.isChecked = true
        binding.chipGroup.setOnCheckedStateChangeListener { _, checkedIds ->
            filterMode = when {
                checkedIds.contains(binding.chipRising.id)  -> Vegetable.Trend.UP
                checkedIds.contains(binding.chipFalling.id) -> Vegetable.Trend.DOWN
                checkedIds.contains(binding.chipStable.id)  -> Vegetable.Trend.STABLE
                else -> null
            }
            applyFilter(binding.etSearch.text.toString())
        }
    }

    private fun applyFilter(query: String) {
        val q = query.lowercase()
        val filtered = Vegetable.ALL.filter { v ->
            val matchesQuery = q.isEmpty() || v.name.lowercase().contains(q) || v.kannada.contains(q)
            val matchesTrend = filterMode == null || v.trend == filterMode
            matchesQuery && matchesTrend
        }
        adapter.updateList(filtered)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
