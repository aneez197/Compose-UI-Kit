package com.composeuikit.feature.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composeuikit.core.data.DashboardType
import com.composeuikit.core.data.repository.DashboardRepository
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.core.model.DashboardMetric
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val metrics: List<DashboardMetric> = emptyList(),
    val chartData: List<ChartDataPoint> = emptyList(),
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: DashboardRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    fun load(type: DashboardType) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getMetrics(type).collect { metrics ->
                _uiState.update { it.copy(metrics = metrics, isLoading = false) }
            }
        }
        viewModelScope.launch {
            repository.getChartData().collect { data ->
                _uiState.update { it.copy(chartData = data) }
            }
        }
    }

    fun refresh(type: DashboardType) {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true) }
            repository.getMetrics(type).collect { metrics ->
                _uiState.update { it.copy(metrics = metrics, isRefreshing = false) }
            }
        }
    }
}
