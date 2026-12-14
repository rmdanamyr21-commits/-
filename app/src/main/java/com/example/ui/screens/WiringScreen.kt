package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.WiringStandardsData
import com.example.ui.components.BladeFuseBadge
import com.example.ui.components.MonospaceCodeChip
import com.example.ui.components.RelaySchematicDiagram
import com.example.ui.components.WireColorSwatch
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.viewmodel.AutoElectricsUiState
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun WiringScreen(
  uiState: AutoElectricsUiState,
  selectedSubTab: Int,
  onSelectSubTab: (Int) -> Unit,
  onSelectRelayPin: (String) -> Unit,
  onSystemVoltageChange: (Int) -> Unit,
  onCurrentAmpsChange: (Float) -> Unit,
  onWireLengthChange: (Float) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    // Sub-section switcher
    val tabs = listOf("ألوان الأسلاك", "الكتاوت والفيوز", "حاسبة الأسلاك")
    SingleChoiceSegmentedButtonRow(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
      tabs.forEachIndexed { index, label ->
        SegmentedButton(
          selected = selectedSubTab == index,
          onClick = { onSelectSubTab(index) },
          shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
          modifier = Modifier.testTag("wiring_tab_$index"),
        ) {
          Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
          )
        }
      }
    }

    when (selectedSubTab) {
      0 -> WireStandardsList(uiState = uiState)
      1 -> RelayAndFusesSection(uiState = uiState, onSelectRelayPin = onSelectRelayPin)
      else ->
        WireCalculatorAndGaugesSection(
          uiState = uiState,
          onSystemVoltageChange = onSystemVoltageChange,
          onCurrentAmpsChange = onCurrentAmpsChange,
          onWireLengthChange = onWireLengthChange,
        )
    }
  }
}

@Composable
private fun WireStandardsList(uiState: AutoElectricsUiState) {
  LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier.fillMaxSize(),
  ) {
    item {
      Text(
        text = "المعايير القياسية لأسلاك السيارات (DIN 72552 & OEM)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = "دليل التعرف على وظيفة كل خط في الضفيرة حسب الرمز واللون والجهد المتوقع.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    items(uiState.allWireStandards, key = { it.id }) { standard ->
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            MonospaceCodeChip(code = standard.terminalCode)
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Text(
                text = standard.wireColor.colorNameAr,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              WireColorSwatch(wireColor = standard.wireColor)
            }
          }

          Text(text = standard.titleAr, style = MaterialTheme.typography.titleSmall)

          Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Text(
              text = "الجهد: ${standard.voltageStateAr}",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }

          Text(
            text = standard.usageAr,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
          )

          Text(
            text = "تنبيه فني: ${standard.safetyNoteAr}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }
}

@Composable
private fun RelayAndFusesSection(
  uiState: AutoElectricsUiState,
  onSelectRelayPin: (String) -> Unit,
) {
  val selectedRelayInfo =
    WiringStandardsData.relayTerminals.find { it.pinLabel == uiState.selectedRelayPin }
      ?: WiringStandardsData.relayTerminals.first()

  LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = Modifier.fillMaxSize(),
  ) {
    item {
      Text(
        text = "مخطط الكتاوت التفاعلي (4 و 5 خطوط)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = "اضغط على أي رقم طرف في المخطط لمعرفة وظيفته وطريقة فحصه:",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }

    item {
      RelaySchematicDiagram(
        selectedPin = uiState.selectedRelayPin,
        onSelectPin = onSelectRelayPin,
      )
    }

    item {
      Card(
        colors =
          CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
          ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            MonospaceCodeChip(code = "PIN ${selectedRelayInfo.pinLabel}")
            Text(text = selectedRelayInfo.titleAr, style = MaterialTheme.typography.titleSmall)
          }
          Text(text = selectedRelayInfo.descriptionAr, style = MaterialTheme.typography.bodySmall)
          Text(
            text = "الفحص: ${selectedRelayInfo.testExpectationAr}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary,
          )
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = "ألوان وقدرات الفيوزات القياسية (ATO / Mini)",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }

    items(uiState.allBladeFuses, key = { "fuse_${it.amps}" }) { fuse ->
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          BladeFuseBadge(amps = fuse.amps, color = fuse.color)
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "${fuse.amps} أمبير — ${fuse.colorNameAr}",
              style = MaterialTheme.typography.titleSmall,
            )
            Text(
              text = fuse.typicalCircuitsAr,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun WireCalculatorAndGaugesSection(
  uiState: AutoElectricsUiState,
  onSystemVoltageChange: (Int) -> Unit,
  onCurrentAmpsChange: (Float) -> Unit,
  onWireLengthChange: (Float) -> Unit,
) {
  val result = uiState.wireCalcResult

  LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = Modifier.fillMaxSize(),
  ) {
    item {
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = "حاسبة مقطع السلك والفيوز المناسب",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )

          // Voltage selector (12V / 24V)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(text = "جهد النظام:", style = MaterialTheme.typography.bodyMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              listOf(12, 24).forEach { volts ->
                FilterChip(
                  selected = uiState.calcSystemVoltage == volts,
                  onClick = { onSystemVoltageChange(volts) },
                  label = {
                    Text(
                      text = "${volts}V",
                      fontFamily = JetBrainsMonoFontFamily,
                      fontWeight = FontWeight.Bold,
                    )
                  },
                  colors =
                    FilterChipDefaults.filterChipColors(
                      selectedContainerColor = MaterialTheme.colorScheme.primary,
                      selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                )
              }
            }
          }

          // Current slider
          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(text = "شدة التيار (الحمل):", style = MaterialTheme.typography.bodyMedium)
              Text(
                text = "${uiState.calcCurrentAmps.roundToInt()} A",
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            Slider(
              value = uiState.calcCurrentAmps,
              onValueChange = onCurrentAmpsChange,
              valueRange = 1f..50f,
              modifier = Modifier.testTag("calc_amps_slider"),
            )
          }

          // Length slider
          Column {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(text = "طول السلك (باتجاه واحد):", style = MaterialTheme.typography.bodyMedium)
              Text(
                text = String.format(Locale.US, "%.1f m", uiState.calcWireLengthMeters),
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary,
              )
            }
            Slider(
              value = uiState.calcWireLengthMeters,
              onValueChange = onWireLengthChange,
              valueRange = 0.5f..10f,
              modifier = Modifier.testTag("calc_length_slider"),
            )
          }

          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

          // Calculated Output Summary
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = "المقطع الموصى به:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Text(
                  text = "${result.recommendedGauge.crossSectionMm2} mm²",
                  fontFamily = JetBrainsMonoFontFamily,
                  fontWeight = FontWeight.Bold,
                  fontSize = 20.sp,
                  color = MaterialTheme.colorScheme.primary,
                )
                MonospaceCodeChip(
                  code = result.recommendedGauge.awg,
                  containerColor = MaterialTheme.colorScheme.secondaryContainer,
                  contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                )
              }
              Text(
                text =
                  String.format(
                    Locale.US,
                    "هبوط الجهد المتوقع: %.2fV (%.1f%%)",
                    result.actualVoltageDropV,
                    result.voltageDropPercent,
                  ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = "الفيوز المقترح",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Spacer(modifier = Modifier.height(4.dp))
              BladeFuseBadge(
                amps = result.recommendedFuse.amps,
                color = result.recommendedFuse.color,
              )
            }
          }
        }
      }
    }

    item {
      Text(
        text = "جدول مقاسات الأسلاك وتحمل الأمبير",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }

    items(uiState.allWireGauges, key = { it.awg }) { gauge ->
      Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column(modifier = Modifier.weight(0.32f)) {
            Text(
              text = "${gauge.crossSectionMm2} mm²",
              fontFamily = JetBrainsMonoFontFamily,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = gauge.awg,
              fontFamily = JetBrainsMonoFontFamily,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Column(modifier = Modifier.weight(0.68f)) {
            Text(
              text = "أقصى تحمل: ${gauge.maxAmpsContinuous}A (فيوز ${gauge.recommendedFuseA}A)",
              style = MaterialTheme.typography.titleSmall,
            )
            Text(
              text = gauge.commonUsesAr,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}
