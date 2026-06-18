package com.composeuikit.core.data.repository

import com.composeuikit.core.data.DashboardType
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.core.model.DashboardMetric
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

interface DashboardRepository {
    fun getMetrics(type: DashboardType): Flow<List<DashboardMetric>>
    fun getChartData(): Flow<List<ChartDataPoint>>
}

@Singleton
class FakeDashboardRepository @Inject constructor() : DashboardRepository {

    override fun getMetrics(type: DashboardType): Flow<List<DashboardMetric>> = flow {
        delay(600)
        emit(SampleDataGenerator.dashboardMetrics(type))
    }

    override fun getChartData(): Flow<List<ChartDataPoint>> = flow {
        delay(400)
        emit(SampleDataGenerator.chartData())
    }
}
