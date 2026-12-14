package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FaultCodesData
import com.example.data.PreferencesRepository
import com.example.data.SensorsData
import com.example.data.WiringStandardsData
import com.example.model.BladeFuseSpec
import com.example.model.CarSensor
import com.example.model.FaultCategory
import com.example.model.FaultCode
import com.example.model.SensorCategory
import com.example.model.WireGaugeSpec
import com.example.model.WireStandard
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class WireCalcResult(
  val recommendedGauge: WireGaugeSpec,
  val requiredMm2: Double,
  val actualVoltageDropV: Double,
  val voltageDropPercent: Double,
  val recommendedFuse: BladeFuseSpec,
)

data class AutoElectricsUiState(
  val isDarkTheme: Boolean = true,
  val homeSearchQuery: String = "",
  val sensorSearchQuery: String = "",
  val selectedSensorCategory: SensorCategory = SensorCategory.ALL,
  val faultSearchQuery: String = "",
  val selectedFaultCategory: FaultCategory = FaultCategory.ALL,
  val bookmarkedSensorIds: Set<String> = emptySet(),
  val bookmarkedFaultCodes: Set<String> = emptySet(),
  val selectedRelayPin: String = "30",
  val calcSystemVoltage: Int = 12,
  val calcCurrentAmps: Float = 15f,
  val calcWireLengthMeters: Float = 3.0f,
  val showBookmarksOnly: Boolean = false,
) {
  val allSensors: List<CarSensor> get() = SensorsData.sensors
  val allFaults: List<FaultCode> get() = FaultCodesData.faultCodes
  val allWireStandards: List<WireStandard> get() = WiringStandardsData.wireStandards
  val allWireGauges: List<WireGaugeSpec> get() = WiringStandardsData.wireGauges
  val allBladeFuses: List<BladeFuseSpec> get() = WiringStandardsData.bladeFuses

  val filteredSensors: List<CarSensor>
    get() {
      val q = sensorSearchQuery.trim().lowercase()
      return allSensors.filter { sensor ->
        val matchesCat =
          selectedSensorCategory == SensorCategory.ALL || sensor.category == selectedSensorCategory
        val matchesBookmark = !showBookmarksOnly || sensor.id in bookmarkedSensorIds
        val matchesQuery =
          q.isEmpty() ||
            sensor.nameAr.lowercase().contains(q) ||
            sensor.nameEn.lowercase().contains(q) ||
            sensor.codeShort.lowercase().contains(q) ||
            sensor.relatedFaultCodes.any { it.lowercase().contains(q) } ||
            sensor.pins.any { it.wireColor.colorNameAr.lowercase().contains(q) }
        matchesCat && matchesBookmark && matchesQuery
      }
    }

  val filteredFaults: List<FaultCode>
    get() {
      val q = faultSearchQuery.trim().lowercase()
      return allFaults.filter { fault ->
        val matchesCat =
          selectedFaultCategory == FaultCategory.ALL || fault.category == selectedFaultCategory
        val matchesBookmark = !showBookmarksOnly || fault.code in bookmarkedFaultCodes
        val matchesQuery =
          q.isEmpty() ||
            fault.code.lowercase().contains(q) ||
            fault.titleAr.lowercase().contains(q) ||
            fault.titleEn.lowercase().contains(q) ||
            fault.relatedSensorNameAr.lowercase().contains(q) ||
            fault.affectedWiresAr.lowercase().contains(q)
        matchesCat && matchesBookmark && matchesQuery
      }
    }

  val homeMatchingSensors: List<CarSensor>
    get() {
      val q = homeSearchQuery.trim().lowercase()
      if (q.isEmpty()) return emptyList()
      return allSensors.filter {
        it.nameAr.lowercase().contains(q) ||
          it.nameEn.lowercase().contains(q) ||
          it.codeShort.lowercase().contains(q) ||
          it.relatedFaultCodes.any { code -> code.lowercase().contains(q) }
      }
    }

  val homeMatchingFaults: List<FaultCode>
    get() {
      val q = homeSearchQuery.trim().lowercase()
      if (q.isEmpty()) return emptyList()
      return allFaults.filter {
        it.code.lowercase().contains(q) ||
          it.titleAr.lowercase().contains(q) ||
          it.titleEn.lowercase().contains(q) ||
          it.relatedSensorNameAr.lowercase().contains(q)
      }
    }

  val homeMatchingWires: List<WireStandard>
    get() {
      val q = homeSearchQuery.trim().lowercase()
      if (q.isEmpty()) return emptyList()
      return allWireStandards.filter {
        it.terminalCode.lowercase().contains(q) ||
          it.titleAr.lowercase().contains(q) ||
          it.commonColorsAr.lowercase().contains(q) ||
          it.usageAr.lowercase().contains(q)
      }
    }

  val wireCalcResult: WireCalcResult
    get() {
      // Copper resistivity ~ 0.0175 ohm*mm2/m. Round-trip length = 2 * L (or L if chassis ground, use 2*L for safety)
      val roundTripLength = calcWireLengthMeters.toDouble() * 2.0
      val maxAllowedDropV = calcSystemVoltage * 0.03 // 3% max drop for automotive sensors/loads
      val rawMm2 = (0.0175 * roundTripLength * calcCurrentAmps) / maxAllowedDropV
      val gauge =
        allWireGauges.firstOrNull {
          it.crossSectionMm2 >= rawMm2 && it.maxAmpsContinuous >= calcCurrentAmps
        } ?: allWireGauges.last()

      val actualDropV = (0.0175 * roundTripLength * calcCurrentAmps) / gauge.crossSectionMm2
      val dropPct = (actualDropV / calcSystemVoltage) * 100.0
      val targetFuseAmps = (calcCurrentAmps * 1.25f).roundToInt().coerceAtLeast(5)
      val fuse =
        allBladeFuses.firstOrNull { it.amps >= targetFuseAmps } ?: allBladeFuses.last()

      return WireCalcResult(
        recommendedGauge = gauge,
        requiredMm2 = rawMm2,
        actualVoltageDropV = actualDropV,
        voltageDropPercent = dropPct,
        recommendedFuse = fuse,
      )
    }
}

class AutoElectricsViewModel(application: Application) : AndroidViewModel(application) {
  private val prefs = PreferencesRepository(application.applicationContext)

  private val _localState = MutableStateFlow(AutoElectricsUiState())

  val uiState: StateFlow<AutoElectricsUiState> =
    combine(
        _localState,
        prefs.isDarkTheme,
        prefs.bookmarkedSensorIds,
        prefs.bookmarkedFaultCodes,
      ) { state, dark, favSensors, favFaults ->
        state.copy(
          isDarkTheme = dark,
          bookmarkedSensorIds = favSensors,
          bookmarkedFaultCodes = favFaults,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AutoElectricsUiState(),
      )

  fun toggleTheme() {
    val next = !uiState.value.isDarkTheme
    viewModelScope.launch { prefs.setDarkTheme(next) }
  }

  fun updateHomeSearch(query: String) {
    _localState.value = _localState.value.copy(homeSearchQuery = query)
  }

  fun updateSensorSearch(query: String) {
    _localState.value = _localState.value.copy(sensorSearchQuery = query)
  }

  fun selectSensorCategory(category: SensorCategory) {
    _localState.value = _localState.value.copy(selectedSensorCategory = category)
  }

  fun updateFaultSearch(query: String) {
    _localState.value = _localState.value.copy(faultSearchQuery = query)
  }

  fun selectFaultCategory(category: FaultCategory) {
    _localState.value = _localState.value.copy(selectedFaultCategory = category)
  }

  fun toggleBookmarksFilter() {
    _localState.value =
      _localState.value.copy(showBookmarksOnly = !_localState.value.showBookmarksOnly)
  }

  fun toggleSensorBookmark(sensorId: String) {
    viewModelScope.launch { prefs.toggleSensorBookmark(sensorId) }
  }

  fun toggleFaultBookmark(faultCode: String) {
    viewModelScope.launch { prefs.toggleFaultBookmark(faultCode) }
  }

  fun selectRelayPin(pin: String) {
    _localState.value = _localState.value.copy(selectedRelayPin = pin)
  }

  fun setCalcSystemVoltage(voltage: Int) {
    _localState.value = _localState.value.copy(calcSystemVoltage = voltage)
  }

  fun setCalcCurrentAmps(amps: Float) {
    _localState.value = _localState.value.copy(calcCurrentAmps = amps)
  }

  fun setCalcWireLength(meters: Float) {
    _localState.value = _localState.value.copy(calcWireLengthMeters = meters)
  }

  fun getSensorById(id: String): CarSensor? = SensorsData.sensors.find { it.id == id }

  fun getFaultByCode(code: String): FaultCode? =
    FaultCodesData.faultCodes.find { it.code.equals(code, ignoreCase = true) }
}
