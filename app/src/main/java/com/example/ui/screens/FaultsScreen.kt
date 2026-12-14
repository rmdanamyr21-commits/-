package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Memory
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.FaultCategory
import com.example.model.FaultCode
import com.example.ui.components.DiagnosticSearchField
import com.example.ui.components.FaultSeverityBadge
import com.example.ui.components.MonospaceCodeChip

@Composable
fun FaultsScreen(
  faults: List<FaultCode>,
  searchQuery: String,
  selectedCategory: FaultCategory,
  bookmarkedCodes: Set<String>,
  showBookmarksOnly: Boolean,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (FaultCategory) -> Unit,
  onToggleBookmarksFilter: () -> Unit,
  onToggleBookmark: (String) -> Unit,
  onOpenFault: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = "دليل أكواد أعطال الحساسات (OBD-II)",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = "ابحث برقم الكود أو اسم الحساس لمعرفة الأسلاك المتضررة وطريقة الفحص.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        DiagnosticSearchField(
          query = searchQuery,
          onQueryChange = onSearchQueryChange,
          placeholder = "ابحث عن كود مثل P0335، P0101، الكرنك...",
          modifier = Modifier.weight(1f),
          testTag = "faults_search_input",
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
            modifier = Modifier.testTag("faults_bookmark_filter"),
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

    item {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(FaultCategory.entries) { category ->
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

    if (faults.isEmpty()) {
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
              imageVector = Icons.Rounded.Memory,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(36.dp),
            )
            Text(text = "لا توجد أكواد أعطال مطابقة", style = MaterialTheme.typography.titleMedium)
          }
        }
      }
    } else {
      items(faults, key = { it.code }) { fault ->
        val isSaved = fault.code in bookmarkedCodes
        Card(
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          shape = RoundedCornerShape(16.dp),
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(16.dp))
              .clickable { onOpenFault(fault.code) }
              .testTag("fault_card_${fault.code}"),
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
              Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                MonospaceCodeChip(
                  code = fault.code,
                  containerColor = MaterialTheme.colorScheme.errorContainer,
                  contentColor = MaterialTheme.colorScheme.onErrorContainer,
                )
                FaultSeverityBadge(severity = fault.severity)
              }

              IconButton(
                onClick = { onToggleBookmark(fault.code) },
                modifier = Modifier.size(48.dp),
              ) {
                Icon(
                  imageVector =
                    if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                  contentDescription = if (isSaved) "إزالة من المحفوظات" else "حفظ الكود",
                  tint =
                    if (isSaved) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }

            Text(
              text = fault.titleAr,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
            )

            Text(
              text = fault.titleEn,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )

            Surface(
              color = MaterialTheme.colorScheme.surfaceVariant,
              shape = RoundedCornerShape(8.dp),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = "الحساس والأسلاك: ${fault.relatedSensorNameAr} — ${fault.affectedWiresAr}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }
    }
  }
}
