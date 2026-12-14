package com.example

import com.example.data.FaultCodesData
import com.example.data.SensorsData
import com.example.data.WiringStandardsData
import com.example.viewmodel.AutoElectricsUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun `all sensor related fault codes exist in fault codes catalog`() {
    val faultMap = FaultCodesData.faultCodes.associateBy { it.code }
    SensorsData.sensors.forEach { sensor ->
      assertTrue("Sensor ${sensor.id} must have pins", sensor.pins.isNotEmpty())
      assertEquals("Pin count mismatch for ${sensor.id}", sensor.wireCount, sensor.pins.size)
      sensor.relatedFaultCodes.forEach { code ->
        assertNotNull("Missing fault code $code referenced by ${sensor.id}", faultMap[code])
      }
    }
  }

  @Test
  fun `wire gauge calculator recommends larger wire for higher amperage`() {
    val lowLoad = AutoElectricsUiState(calcSystemVoltage = 12, calcCurrentAmps = 5f, calcWireLengthMeters = 2f)
    val highLoad = AutoElectricsUiState(calcSystemVoltage = 12, calcCurrentAmps = 35f, calcWireLengthMeters = 5f)

    assertTrue(
      highLoad.wireCalcResult.recommendedGauge.crossSectionMm2 >
        lowLoad.wireCalcResult.recommendedGauge.crossSectionMm2,
    )
    assertTrue(highLoad.wireCalcResult.recommendedFuse.amps >= 35)
    assertTrue(WiringStandardsData.wireStandards.isNotEmpty())
  }

  @Test
  fun `home search finds crankshaft sensor and P0335 fault`() {
    val state = AutoElectricsUiState(homeSearchQuery = "P0335")
    assertTrue(state.homeMatchingFaults.any { it.code == "P0335" })
    assertTrue(state.homeMatchingSensors.any { it.id == "ckp_hall" })
  }
}
