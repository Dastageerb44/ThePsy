package org.psy.psy.utils

import kotlin.test.Test
import kotlin.test.assertTrue

class TimeProviderTest {
    
    @Test
    fun testCurrentTimeMillis() {
        val timestamp1 = TimeProvider.currentTimeMillis()
        
        // Sleep for a small amount to ensure time difference
        Thread.sleep(10)
        
        val timestamp2 = TimeProvider.currentTimeMillis()
        
        // Verify that timestamp2 is greater than timestamp1
        assertTrue(timestamp2 > timestamp1, "Second timestamp should be greater than first")
        
        // Verify that timestamps are reasonable (after year 2020)
        val year2020InMillis = 1577836800000L // January 1, 2020
        assertTrue(timestamp1 > year2020InMillis, "Timestamp should be after year 2020")
        assertTrue(timestamp2 > year2020InMillis, "Timestamp should be after year 2020")
    }
}