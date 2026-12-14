package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.SensorCategory
import com.example.ui.components.DiagnosticSearchField
import com.example.ui.components.MonospaceCodeChip

@Composable
fun SensorsScreen(
  sensors: List<com.example.model.CarSensor>,
  searchQuery: String,
  selectedCategory: SensorCategory,
  bookmarkedIds: Set<String>,
  showBookmarksOnly: Boolean,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (SensorCategory) -> Unit,
  onToggleBookmarksFilter: () -> Unit,
  onToggleBookmark: (String) -> Unit,
  onOpenSensor: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    // Visual Header Banner
    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Box(modifier = Modifier.fillMaxWidth().height(132.dp)) {
          Image(
            painter = painterResource(id = R.drawable.img_sensors_diagram_1797239544804),
            contentDescription = "مخطط توصيل حساسات السيارة",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.horizontalGradient(
                    colors = listOf(Color(0xE60B1017), Color(0x880B1017)),
                  ),
                ),
          )
          Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Bottom,
          ) {
            Text(
              text = "حساسات السيارة وتوصيلاتها",
              style = MaterialTheme.typography.titleLarge,
              color = Color.White,
            )
            Text(
              text = "اختر الحساس لعرض ترتيب أطراف الفيشة (Pinout) وفحص الأفوميتر والأكواد المرتبطة",
              style = MaterialTheme.typography.bodySmall,
              color = Color(0xFFCBD5E1),
              maxLines = 2,
            )
          }
        }
      }
    }

    // Search + Bookmark filter row
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        DiagnosticSearchField(
          query = searchQuery,
          onQueryChange = onSearchQueryChange,
          placeholder = "ابحث بالاسم، الرمز MAF، أو كود العطل...",
          modifier = Modifier.weight(1f),
          testTag = "sensors_search_input",
        )
        Surface(
          color =
            if (showBookmarksOnly) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.surface,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.size(54.dp),
        ) {
          IconButton(
            onClick = onToggleBookmarksFilter,
            modifier = Modifier.testTag("sensors_bookmark_filter"),
          ) {
            Icon(
              imageVector =
                if (showBookmarksOnly) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
              contentDescription = "تصفية المحفوظات",
              tint =
                if (showBookmarksOnly) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.primary,
            )
          }
        }
      }
    }

    // Category Filter Chips
    item {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(SensorCategory.entries) { category ->
          FilterChip(
            selected = selectedCategory == category,
            onClick = { onSelectCategory(category) },
            label = { Text(text = category.labelAr) },
            colors =
              FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primary,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
              ),
          )
        }
      }
    }

    if (sensors.isEmpty()) {
      item {
        Surface(
          color = MaterialTheme.colorScheme.surface,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Sensors,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(36.dp),
            )
            Text(text = "لا توجد حساسات مطابقة", style = MaterialTheme.typography.titleMedium)
          }
        }
      }
    } else {
      items(sensors, key = { it.id }) { sensor ->
        val isSaved = sensor.id in bookmarkedIds
        Card(
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          shape = RoundedCornerShape(18.dp),
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(18.dp))
              .clickable { onOpenSensor(sensor.id) }
              .testTag("sensor_card_${sensor.id}"),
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
              Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                MonospaceCodeChip(
                  code = sensor.codeShort,
                  containerColor = MaterialTheme.colorScheme.secondaryContainer,
                  contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                Surface(
                  color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                  shape = RoundedCornerShape(8.dp),
                ) {
                  Text(
                    text = "${sensor.wireCount} أسلاك",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
              }

              IconButton(
                onClick = { onToggleBookmark(sensor.id) },
                modifier = Modifier.size(48.dp),
              ) {
                Icon(
                  imageVector =
                    if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                  contentDescription = if (isSaved) "إزالة من المحفوظات" else "حفظ الحساس",
                  tint =
                    if (isSaved) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = sensor.nameAr,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = sensor.nameEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }

            Text(
              text = "الإشارة: ${sensor.signalTypeAr}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.secondary,
            )

            // Wire color dots + linked fault codes preview
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Text(
                  text = "الأسلاك:",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                sensor.pins.forEach { pin ->
                  Box(
                    modifier =
                      Modifier.size(16.dp)
                        .clip(CircleShape)
                        .background(pin.wireColor.primaryColor)
                        .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape),
                  )
                }
              }

              Text(
                text = sensor.relatedFaultCodes.take(3).joinToString(" • "),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }
  }
}
