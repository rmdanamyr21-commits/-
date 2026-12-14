package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Cable
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.DiagnosticSearchField
import com.example.ui.components.FaultSeverityBadge
import com.example.ui.components.MonospaceCodeChip
import com.example.ui.components.WireColorSwatch
import com.example.viewmodel.AutoElectricsUiState

@Composable
fun HomeScreen(
  uiState: AutoElectricsUiState,
  onSearchQueryChange: (String) -> Unit,
  onNavigateToWiring: (Int) -> Unit,
  onNavigateToSensors: () -> Unit,
  onNavigateToFaults: () -> Unit,
  onOpenSensor: (String) -> Unit,
  onOpenFault: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Hero Diagnostic Banner
    item {
      Card(
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Box(modifier = Modifier.fillMaxWidth().height(196.dp)) {
          Image(
            painter = painterResource(id = R.drawable.img_hero_automotive_1797239544340),
            contentDescription = "مخطط ضفيرة وحساسات المحرك",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        Color(0x660B1017),
                        Color(0xCC0B1017),
                        Color(0xF20B1017),
                      ),
                  ),
                ),
          )
          Column(
            modifier = Modifier.fillMaxSize().padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
          ) {
            Surface(
              color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)),
              shape = RoundedCornerShape(20.dp),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.ElectricBolt,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = "المرجع الميداني لكهرباء السيارات",
                  style = MaterialTheme.typography.labelMedium,
                  color = Color(0xFFFDE68A),
                )
              }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Text(
                text = "دليل الأسلاك والحساسات والأعطال",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
              )
              Text(
                text = "ألوان ضفيرة السيارة، توصيلات الحساسات التفاعلية، وأكواد OBD-II وطرق الفحص بالأفوميتر",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFCBD5E1),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatChip(label = "${uiState.allSensors.size} حساساً")
                StatChip(label = "${uiState.allFaults.size} كود عطل")
                StatChip(label = "${uiState.allWireStandards.size} معايير أسلاك")
              }
            }
          }
        }
      }
    }

    // Universal Search Bar
    item {
      DiagnosticSearchField(
        query = uiState.homeSearchQuery,
        onQueryChange = onSearchQueryChange,
        placeholder = "ابحث عن كود P0335، حساس الكرنك، أو سلك CAN...",
        testTag = "home_search_input",
      )
    }

    // Live Search Results when query is non-empty
    if (uiState.homeSearchQuery.isNotBlank()) {
      val sensors = uiState.homeMatchingSensors
      val faults = uiState.homeMatchingFaults
      val wires = uiState.homeMatchingWires

      if (sensors.isEmpty() && faults.isEmpty() && wires.isEmpty()) {
        item {
          Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(24.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.WarningAmber,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp),
              )
              Text(
                text = "لم يتم العثور على نتائج مطابقة",
                style = MaterialTheme.typography.titleMedium,
              )
              Text(
                text = "جرّب البحث بكود مثل P0335 أو اسم مثل MAF أو الكرنك أو 5V",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      } else {
        if (faults.isNotEmpty()) {
          item {
            SectionTitle(title = "أكواد الأعطال المطابقة (${faults.size})")
          }
          items(faults.take(5), key = { "search_fault_${it.code}" }) { fault ->
            Card(
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
              shape = RoundedCornerShape(14.dp),
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(14.dp))
                  .clickable { onOpenFault(fault.code) },
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                MonospaceCodeChip(code = fault.code)
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = fault.titleAr,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Text(
                    text = fault.relatedSensorNameAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                FaultSeverityBadge(severity = fault.severity)
              }
            }
          }
        }

        if (sensors.isNotEmpty()) {
          item {
            SectionTitle(title = "الحساسات المطابقة (${sensors.size})")
          }
          items(sensors.take(5), key = { "search_sensor_${it.id}" }) { sensor ->
            Card(
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
              shape = RoundedCornerShape(14.dp),
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(14.dp))
                  .clickable { onOpenSensor(sensor.id) },
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                MonospaceCodeChip(
                  code = sensor.codeShort,
                  containerColor = MaterialTheme.colorScheme.secondaryContainer,
                  contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = sensor.nameAr,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                  Text(
                    text = "${sensor.wireCount} أسلاك • ${sensor.signalTypeAr}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
                Icon(
                  imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                  contentDescription = "عرض الحساس",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            }
          }
        }

        if (wires.isNotEmpty()) {
          item {
            SectionTitle(title = "معايير الأسلاك المطابقة (${wires.size})")
          }
          items(wires, key = { "search_wire_${it.id}" }) { wire ->
            Card(
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
              shape = RoundedCornerShape(14.dp),
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(14.dp))
                  .clickable { onNavigateToWiring(0) },
            ) {
              Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                WireColorSwatch(wireColor = wire.wireColor)
                Column(modifier = Modifier.weight(1f)) {
                  Text(text = "${wire.terminalCode} — ${wire.titleAr}", style = MaterialTheme.typography.titleSmall)
                  Text(
                    text = wire.voltageStateAr,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }
    } else {
      // Quick Access Grid
      item {
        SectionTitle(title = "الأقسام الرئيسية")
      }

      item {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            QuickSectionCard(
              title = "أسلاك الضفيرة",
              subtitle = "ألوان DIN والـ CAN-Bus",
              icon = Icons.Rounded.Cable,
              accent = MaterialTheme.colorScheme.primary,
              onClick = { onNavigateToWiring(0) },
              modifier = Modifier.weight(1f).testTag("home_card_wiring"),
            )
            QuickSectionCard(
              title = "توصيلات الحساسات",
              subtitle = "Pinout وفحص الأفوميتر",
              icon = Icons.Rounded.Sensors,
              accent = MaterialTheme.colorScheme.secondary,
              onClick = onNavigateToSensors,
              modifier = Modifier.weight(1f).testTag("home_card_sensors"),
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            QuickSectionCard(
              title = "أكواد الأعطال DTC",
              subtitle = "أعطال الحساسات والأسلاك",
              icon = Icons.Rounded.Memory,
              accent = MaterialTheme.colorScheme.error,
              onClick = onNavigateToFaults,
              modifier = Modifier.weight(1f).testTag("home_card_faults"),
            )
            QuickSectionCard(
              title = "حاسبة السلك والفيوز",
              subtitle = "الكتاوت ومقاس mm²",
              icon = Icons.Rounded.Calculate,
              accent = MaterialTheme.colorScheme.tertiary,
              onClick = { onNavigateToWiring(2) },
              modifier = Modifier.weight(1f).testTag("home_card_calculator"),
            )
          }
        }
      }

      // Bookmarks if any saved
      val savedSensors = uiState.allSensors.filter { it.id in uiState.bookmarkedSensorIds }
      val savedFaults = uiState.allFaults.filter { it.code in uiState.bookmarkedFaultCodes }
      if (savedSensors.isNotEmpty() || savedFaults.isNotEmpty()) {
        item {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Bookmark,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            SectionTitle(title = "المحفوظات السريعة")
          }
        }
        item {
          LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(savedSensors, key = { "bm_sensor_${it.id}" }) { sensor ->
              BookmarkPillCard(
                code = sensor.codeShort,
                title = sensor.nameAr,
                isFault = false,
                onClick = { onOpenSensor(sensor.id) },
              )
            }
            items(savedFaults, key = { "bm_fault_${it.code}" }) { fault ->
              BookmarkPillCard(
                code = fault.code,
                title = fault.titleAr,
                isFault = true,
                onClick = { onOpenFault(fault.code) },
              )
            }
          }
        }
      }

      // Popular Sensors Strip
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          SectionTitle(title = "حساسات أساسية في المحرك")
          Text(
            text = "عرض الكل",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier =
              Modifier.clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onNavigateToSensors)
                .padding(horizontal = 8.dp, vertical = 6.dp),
          )
        }
      }

      item {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          items(uiState.allSensors.take(6), key = { "featured_${it.id}" }) { sensor ->
            Card(
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
              shape = RoundedCornerShape(16.dp),
              modifier =
                Modifier.width(210.dp)
                  .clip(RoundedCornerShape(16.dp))
                  .clickable { onOpenSensor(sensor.id) },
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  MonospaceCodeChip(
                    code = sensor.codeShort,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                  )
                  Text(
                    text = "${sensor.wireCount} أسلاك",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
                Text(
                  text = sensor.nameAr,
                  style = MaterialTheme.typography.titleSmall,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                  sensor.pins.forEach { pin ->
                    Box(
                      modifier =
                        Modifier.size(12.dp)
                          .clip(RoundedCornerShape(6.dp))
                          .background(pin.wireColor.primaryColor),
                    )
                  }
                }
              }
            }
          }
        }
      }

      // Workshop Golden Safety Rules
      item {
        Card(
          colors =
            CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
            ),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
          shape = RoundedCornerShape(18.dp),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Shield,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = "قواعد ذهبية لفحص كهرباء السيارات",
                style = MaterialTheme.typography.titleMedium,
              )
            }
            SafetyRuleLine("1. لا تفحص أسلاك الحساسات أو كمبيوتر السيارة بمصباح فحص اللمبة العادية؛ استخدم أفوميتر رقمي (10MΩ) فقط.")
            SafetyRuleLine("2. خط 5V المرجعي مشترك أحياناً؛ قصر حساس واحد يسقط عدة حساسات معاً.")
            SafetyRuleLine("3. افحص دائماً هبوط الجهد على الأرضي (SGND و 31) قبل تبديل أي حساس سليم.")
          }
        }
      }
    }
  }
}

@Composable
private fun StatChip(label: String) {
  Surface(
    color = Color.White.copy(alpha = 0.14f),
    shape = RoundedCornerShape(8.dp),
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      color = Color.White,
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
    )
  }
}

@Composable
private fun SectionTitle(title: String) {
  Text(
    text = title,
    style = MaterialTheme.typography.titleMedium,
    fontWeight = FontWeight.Bold,
    color = MaterialTheme.colorScheme.onBackground,
  )
}

@Composable
private fun QuickSectionCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  accent: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    shape = RoundedCornerShape(18.dp),
    modifier = modifier.clip(RoundedCornerShape(18.dp)).clickable(onClick = onClick),
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Surface(
        color = accent.copy(alpha = 0.16f),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.size(44.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = accent,
            modifier = Modifier.size(24.dp),
          )
        }
      }
      Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }
  }
}

@Composable
private fun BookmarkPillCard(
  code: String,
  title: String,
  isFault: Boolean,
  onClick: () -> Unit,
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    shape = RoundedCornerShape(14.dp),
    modifier = Modifier.width(190.dp).clip(RoundedCornerShape(14.dp)).clickable(onClick = onClick),
  ) {
    Column(
      modifier = Modifier.padding(12.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      MonospaceCodeChip(
        code = code,
        containerColor =
          if (isFault) MaterialTheme.colorScheme.errorContainer
          else MaterialTheme.colorScheme.primaryContainer,
        contentColor =
          if (isFault) MaterialTheme.colorScheme.onErrorContainer
          else MaterialTheme.colorScheme.onPrimaryContainer,
      )
      Text(
        text = title,
        style = MaterialTheme.typography.bodySmall,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun SafetyRuleLine(text: String) {
  Text(
    text = text,
    style = MaterialTheme.typography.bodySmall,
    color = MaterialTheme.colorScheme.onSurface,
  )
}
