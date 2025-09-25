package com.example.swetaportfoliodemoapp.presentation.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.swetaportfoliodemoapp.R
import com.example.swetaportfoliodemoapp.databinding.ActivityPortfolioBinding
import com.example.swetaportfoliodemoapp.presentation.ui.adapter.HoldingsAdapter
import com.example.swetaportfoliodemoapp.presentation.viewmodel.PortfolioViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PortfolioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPortfolioBinding
    private val viewModel: PortfolioViewModel by viewModels()
    private lateinit var adapter: HoldingsAdapter
    private var isExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_portfolio)
        binding.lifecycleOwner = this
        binding.viewModel = viewModel
        binding.bottomNavigationView.selectedItemId = R.id.nav_portfolio

        binding.rvHoldings.layoutManager = LinearLayoutManager(this)
        adapter = HoldingsAdapter()
        binding.rvHoldings.adapter = adapter

        // Observe holdings
        viewModel.holdings.observe(this) {
            adapter.updateData(it)
        }

        // Observe summary
        viewModel.summary.observe(this) {
            binding.summary = it
        }

        binding.tvExpandCollapse.setOnClickListener {
            binding.summaryLayout.visibility =
                if (binding.summaryLayout.visibility == View.GONE) {
                    View.VISIBLE
                } else {
                    View.GONE
                }
        }

        viewModel.loadPortfolio()
    }
}
