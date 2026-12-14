package com.example.model

import androidx.compose.ui.graphics.Color

enum class SensorCategory(val labelAr: String) {
  ALL("الكل"),
  ENGINE_IGNITION("المحرك والإشعال"),
  AIR_FUEL("الهواء والوقود"),
  EXHAUST("العادم والبيئة"),
  TEMP_PRESSURE("الحرارة والضغط"),
  CHASSIS_SPEED("الشاصيه والسرعة"),
}

enum class PinRole(val labelAr: String, val badgeText: String) {
  POWER_12V("تغذية 12 فولت (سويتش)", "12V+"),
  REF_5V("تغذية مرجعية 5 فولت (ECU)", "5V REF"),
  SIGNAL("إشارة الحساس للكمبيوتر", "SIG"),
  GROUND("أرضي حساس / كمبيوتر", "GND"),
  HEATER_POS("سخان الحساس (+)", "HTR+"),
  HEATER_NEG("سخان الحساس (- تحكم)", "HTR-"),
  AC_POS("إشارة حثية (+)", "AC+"),
  AC_NEG("إشارة حثية (-)", "AC-"),
  PWM("تحكم نبضي PWM", "PWM"),
}

data class WireColorSpec(
  val primaryColor: Color,
  val stripeColor: Color? = null,
  val colorNameAr: String,
)

data class SensorPin(
  val pinNumber: Int,
  val role: PinRole,
  val wireColor: WireColorSpec,
  val voltageSpec: String,
  val descriptionAr: String,
)

data class CarSensor(
  val id: String,
  val nameAr: String,
  val nameEn: String,
  val codeShort: String,
  val category: SensorCategory,
  val wireCount: Int,
  val signalTypeAr: String,
  val locationAr: String,
  val functionAr: String,
  val pins: List<SensorPin>,
  val multimeterTestStepsAr: List<String>,
  val symptomsAr: List<String>,
  val relatedFaultCodes: List<String>,
)

enum class FaultCategory(val labelAr: String) {
  ALL("الكل"),
  AIR_FUEL("الهواء والوقود P01xx"),
  IGNITION_TIMING("الكرنك والكام P03xx"),
  EXHAUST_EMISSIONS("العادم P04xx"),
  SPEED_PRESSURE("السرعة والضغط P05xx"),
  CHASSIS_ABS("ABS والشاصيه C0xxx"),
  NETWORK_CAN("شبكة CAN U0xxx"),
}

enum class FaultSeverity(val labelAr: String) {
  CRITICAL("حرج - يوقف أو يضعف المحرك"),
  MODERATE("متوسط - يؤثر على الأداء والصرف"),
  WARNING("تنبيه - فحص وقائي"),
}

data class FaultCode(
  val code: String,
  val titleAr: String,
  val titleEn: String,
  val category: FaultCategory,
  val severity: FaultSeverity,
  val relatedSensorId: String?,
  val relatedSensorNameAr: String,
  val affectedWiresAr: String,
  val symptomsAr: List<String>,
  val possibleCausesAr: List<String>,
  val electricalCheckStepsAr: List<String>,
)

data class WireStandard(
  val id: String,
  val terminalCode: String,
  val titleAr: String,
  val commonColorsAr: String,
  val wireColor: WireColorSpec,
  val voltageStateAr: String,
  val usageAr: String,
  val safetyNoteAr: String,
)

data class WireGaugeSpec(
  val awg: String,
  val crossSectionMm2: Double,
  val maxAmpsContinuous: Int,
  val recommendedFuseA: Int,
  val commonUsesAr: String,
)

data class BladeFuseSpec(
  val amps: Int,
  val colorNameAr: String,
  val color: Color,
  val typicalCircuitsAr: String,
)

data class RelayTerminalInfo(
  val pinLabel: String,
  val titleAr: String,
  val descriptionAr: String,
  val testExpectationAr: String,
)
