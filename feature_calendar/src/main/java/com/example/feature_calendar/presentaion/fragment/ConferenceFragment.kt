package com.example.feature_calendar.presentaion.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.core.presentation.navigation.Navigation
import com.example.feature_calendar.databinding.ConferenceLayoutBinding
import com.example.feature_calendar.presentaion.ConferenceUiState
import com.example.feature_calendar.presentaion.adapter.ConferenceAdapter
import com.example.feature_calendar.presentaion.model.ConferenceUI
import com.example.feature_calendar.presentaion.view_model.ConferenceViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

class ConferenceFragment: Fragment() {

    var _binding : ConferenceLayoutBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ConferenceAdapter
    private val viewModel: ConferenceViewModel by viewModel()
    private val navigation: Navigation by inject()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ConferenceLayoutBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViews()

        adapter = ConferenceAdapter {
            navigation.openConferenceInfoScreen()
        }
        binding.recyclerView.adapter = adapter
        loadData()
        setupObservers()
    }

    private fun initViews() {
        showLoading(false)
    }

    private fun showLoading(loading: Boolean) {
        binding.progressView.isVisible = loading
    }

    private fun setupObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is ConferenceUiState.Loading -> {
                        showLoading(true)
                    }
                    is ConferenceUiState.Success -> showConferences(state.conferences)
                    is ConferenceUiState.Error -> showError(state.message)
                }
            }
        }
    }

    private fun loadData() {
        viewModel.loadConferences()
    }

    private fun showConferences(conferences: List<ConferenceUI>) {
        binding.progressView.isVisible = false

        val grouped = viewModel.groupConferencesByMonth(conferences)
        adapter.submitList(grouped)
    }

    private fun showError(message: String) {
        showLoading(false)
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}