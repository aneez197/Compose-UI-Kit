package com.composeuikit.app

import com.composeuikit.core.data.SampleDataGenerator
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleDataGeneratorTest {

    @Test
    fun chartData_hasExpectedSize() {
        val data = SampleDataGenerator.chartData(7)
        assertTrue(data.size == 7)
    }

    @Test
    fun products_areNotEmpty() {
        assertTrue(SampleDataGenerator.products().isNotEmpty())
    }
}
