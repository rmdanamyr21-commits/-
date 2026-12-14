package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.FaultSeverity
import com.example.model.SensorPin
import com.example.model.WireColorSpec
import com.example.ui.theme.DiagnosticGreen
import com.example.ui.theme.DiagnosticRed
import com.example.ui.theme.DiagnosticYellow
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun DiagnosticSearchField(
  query: String,
  onQueryChange: (String) -> Unit,
  placeholder: String,
  modifier: Modifier = Modifier,
  testTag: String = "search_input",
) {
  OutlinedTextField(
    value = query,
    onValueChange = onQueryChange,
    modifier = modifier.fillMaxWidth().testTag(testTag),
    placeholder = {
      Text(
        text = placeholder,
        style = MaterialTheme.typography.bodyMedium,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    },
    leadingIcon = {
      Icon(
        imageVector = Icons.Rounded.Search,
        contentDescription = "بحث",
        tint = MaterialTheme.colorScheme.primary,
      )
    },
    trailingIcon = {
      if (query.isNotEmpty()) {
        IconButton(onClick = { onQueryChange("") }) {
          Icon(
            imageVector = Icons.Rounded.Close,
            contentDescription = "مسح البحث",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    },
    singleLine = true,
    shape = RoundedCornerShape(16.dp),
    colors =
      OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
        focusedContainerColor = MaterialTheme.colorScheme.surface,
        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
      ),
  )
}

@Composable
fun MonospaceCodeChip(
  code: String,
  containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
  contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = containerColor,
    contentColor = contentColor,
    shape = RoundedCornerShape(8.dp),
    modifier = modifier,
  ) {
    Text(
      text = code,
      fontFamily = JetBrainsMonoFontFamily,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
    )
  }
}

@Composable
fun FaultSeverityBadge(severity: FaultSeverity, modifier: Modifier = Modifier) {
  val (bg, fg, shortLabel) =
    when (severity) {
      FaultSeverity.CRITICAL ->
        Triple(DiagnosticRed.copy(alpha = 0.16f), DiagnosticRed, "حرج")
      FaultSeverity.MODERATE ->
        Triple(DiagnosticYellow.copy(alpha = 0.18f), DiagnosticYellow, "متوسط")
      FaultSeverity.WARNING ->
        Triple(DiagnosticGreen.copy(alpha = 0.16f), DiagnosticGreen, "تنبيه")
    }
  Surface(
    color = bg,
    shape = RoundedCornerShape(8.dp),
    border = BorderStroke(1.dp, fg.copy(alpha = 0.4f)),
    modifier = modifier,
  ) {
    Text(
      text = shortLabel,
      color = fg,
      style = MaterialTheme.typography.labelMedium,
      fontWeight = FontWeight.Bold,
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
    )
  }
}

@Composable
fun WireColorSwatch(wireColor: WireColorSpec, modifier: Modifier = Modifier) {
  Box(
    modifier =
      modifier
        .width(42.dp)
        .height(14.dp)
        .clip(RoundedCornerShape(7.dp))
        .background(wireColor.primaryColor)
        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(7.dp)),
    contentAlignment = Alignment.Center,
  ) {
    if (wireColor.stripeColor != null) {
      Box(
        modifier =
          Modifier.fillMaxWidth().height(4.dp).background(wireColor.stripeColor),
      )
    }
  }
}

@Composable
fun BladeFuseBadge(amps: Int, color: Color, modifier: Modifier = Modifier) {
  Surface(
    color = color.copy(alpha = 0.22f),
    border = BorderStroke(1.5.dp, color),
    shape = RoundedCornerShape(10.dp),
    modifier = modifier.size(width = 58.dp, height = 42.dp),
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Text(
        text = "${amps}A",
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}

/**
 * Interactive automotive connector plug schematic drawn with Jetpack Compose Canvas + clickable pin chips.
 */
@Composable
fun ConnectorPinoutDiagram(
  pins: List<SensorPin>,
  selectedPinNumber: Int,
  onPinSelected: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val housingColor = MaterialTheme.colorScheme.surfaceVariant
  val borderColor = MaterialTheme.colorScheme.outline
  val primaryGlow = MaterialTheme.colorScheme.primary
  val pinMetalColor = Color(0xFFCBD5E1)

  Column(
    modifier = modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    // Visual Connector Housing + Wires
    Canvas(modifier = Modifier.fillMaxWidth().height(138.dp)) {
      val count = pins.size.coerceAtLeast(1)
      val housingWidth = (size.width * 0.84f).coerceAtLeast(180f)
      val housingLeft = (size.width - housingWidth) / 2f
      val housingTop = 26.dp.toPx()
      val housingHeight = 62.dp.toPx()

      // Connector top lock clip
      val clipWidth = housingWidth * 0.34f
      drawRoundRect(
        color = borderColor,
        topLeft = Offset((size.width - clipWidth) / 2f, 10.dp.toPx()),
        size = Size(clipWidth, 20.dp.toPx()),
        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
      )

      // Connector body
      drawRoundRect(
        color = housingColor,
        topLeft = Offset(housingLeft, housingTop),
        size = Size(housingWidth, housingHeight),
        cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx()),
      )
      drawRoundRect(
        color = borderColor,
        topLeft = Offset(housingLeft, housingTop),
        size = Size(housingWidth, housingHeight),
        cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx()),
        style = Stroke(width = 2.dp.toPx()),
      )

      // Draw pins & colored wires
      val step = housingWidth / (count + 1)
      pins.forEachIndexed { index, pin ->
        val cx = housingLeft + step * (index + 1)
        val cy = housingTop + housingHeight / 2f
        val isSelected = pin.pinNumber == selectedPinNumber

        // Colored wire coming down out of connector
        val wireStartY = housingTop + housingHeight
        val wireEndY = size.height - 6.dp.toPx()
        drawLine(
          color = pin.wireColor.primaryColor,
          start = Offset(cx, wireStartY),
          end = Offset(cx, wireEndY),
          strokeWidth = 9.dp.toPx(),
          cap = StrokeCap.Round,
        )
        if (pin.wireColor.stripeColor != null) {
          drawLine(
            color = pin.wireColor.stripeColor,
            start = Offset(cx, wireStartY),
            end = Offset(cx, wireEndY),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round,
          )
        }

        // Pin socket circle
        if (isSelected) {
          drawCircle(
            color = primaryGlow.copy(alpha = 0.28f),
            radius = 18.dp.toPx(),
            center = Offset(cx, cy),
          )
          drawCircle(
            color = primaryGlow,
            radius = 15.dp.toPx(),
            center = Offset(cx, cy),
            style = Stroke(width = 2.5.dp.toPx()),
          )
        }
        drawCircle(
          color = Color(0xFF0B1017),
          radius = 11.dp.toPx(),
          center = Offset(cx, cy),
        )
        // Metallic blade/pin inside cavity
        drawRoundRect(
          color = if (isSelected) primaryGlow else pinMetalColor,
          topLeft = Offset(cx - 3.5.dp.toPx(), cy - 6.dp.toPx()),
          size = Size(7.dp.toPx(), 12.dp.toPx()),
          cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx()),
        )
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    // Interactive Pin Selector Row (48dp+ touch targets)
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
      pins.forEach { pin ->
        val selected = pin.pinNumber == selectedPinNumber
        val bg by
          animateColorAsState(
            targetValue =
              if (selected) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.surfaceVariant,
            label = "pinBg",
          )
        val fg =
          if (selected) MaterialTheme.colorScheme.onPrimary
          else MaterialTheme.colorScheme.onSurface

        Surface(
          color = bg,
          contentColor = fg,
          shape = RoundedCornerShape(12.dp),
          border =
            if (selected) null
            else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
          modifier =
            Modifier.weight(1f)
              .clip(RoundedCornerShape(12.dp))
              .clickable { onPinSelected(pin.pinNumber) }
              .testTag("sensor_pin_${pin.pinNumber}"),
        ) {
          Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Text(
              text = "PIN ${pin.pinNumber}",
              fontFamily = JetBrainsMonoFontFamily,
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp,
            )
            Text(
              text = pin.role.badgeText,
              fontFamily = JetBrainsMonoFontFamily,
              fontSize = 10.sp,
              maxLines = 1,
            )
          }
        }
      }
    }
  }
}

/**
 * Interactive 5-pin Bosch Automotive Relay diagram.
 */
@Composable
fun RelaySchematicDiagram(
  selectedPin: String,
  onSelectPin: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val surfaceBg = MaterialTheme.colorScheme.surfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val accent = MaterialTheme.colorScheme.primary
  val cyan = MaterialTheme.colorScheme.secondary

  Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(18.dp))
          .background(surfaceBg)
          .border(1.dp, outline, RoundedCornerShape(18.dp))
          .padding(16.dp),
    ) {
      Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        // Top terminal: 87
        RelayPinButton(
          label = "87",
          subtitle = "مخرج الحمل (NO)",
          selected = selectedPin == "87",
          onClick = { onSelectPin("87") },
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Middle row: 85 (left), center schematic 87a, 86 (right)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          RelayPinButton(
            label = "85",
            subtitle = "ملف (-)",
            selected = selectedPin == "85",
            onClick = { onSelectPin("85") },
          )

          // Mini schematic canvas in center
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(modifier = Modifier.size(width = 110.dp, height = 56.dp)) {
              // Coil box
              drawRoundRect(
                color = cyan,
                topLeft = Offset(10.dp.toPx(), 16.dp.toPx()),
                size = Size(34.dp.toPx(), 24.dp.toPx()),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                style = Stroke(width = 2.dp.toPx()),
              )
              // Dashed magnetic link
              drawLine(
                color = cyan.copy(alpha = 0.7f),
                start = Offset(46.dp.toPx(), 28.dp.toPx()),
                end = Offset(66.dp.toPx(), 28.dp.toPx()),
                strokeWidth = 1.5.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f),
              )
              // Switch contact
              drawLine(
                color = accent,
                start = Offset(74.dp.toPx(), 44.dp.toPx()),
                end = Offset(92.dp.toPx(), 12.dp.toPx()),
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round,
              )
            }
            RelayPinButton(
              label = "87a",
              subtitle = "مغلق (NC)",
              selected = selectedPin == "87a",
              onClick = { onSelectPin("87a") },
            )
          }

          RelayPinButton(
            label = "86",
            subtitle = "ملف (+)",
            selected = selectedPin == "86",
            onClick = { onSelectPin("86") },
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Bottom terminal: 30
        RelayPinButton(
          label = "30",
          subtitle = "دخل البطارية (+)",
          selected = selectedPin == "30",
          onClick = { onSelectPin("30") },
        )
      }
    }
  }
}

@Composable
private fun RelayPinButton(
  label: String,
  subtitle: String,
  selected: Boolean,
  onClick: () -> Unit,
) {
  Surface(
    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
    contentColor =
      if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
    shape = RoundedCornerShape(10.dp),
    border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    modifier =
      Modifier.clip(RoundedCornerShape(10.dp))
        .clickable(onClick = onClick)
        .testTag("relay_pin_$label"),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Text(
        text = label,
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.labelSmall,
        textAlign = TextAlign.Center,
      )
    }
  }
}
