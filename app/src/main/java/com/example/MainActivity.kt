package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cable
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.rounded.Cable
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.FaultDetailScreen
import com.example.ui.screens.FaultsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SensorDetailScreen
import com.example.ui.screens.SensorsScreen
import com.example.ui.screens.WiringScreen
import com.example.ui.theme.AutoElectricsTheme
import com.example.viewmodel.AutoElectricsViewModel

object AppRoutes {
  const val ROUTE_HOME = "home"
  const val ROUTE_WIRING = "wiring"
  const val ROUTE_SENSORS = "sensors"
  const val ROUTE_FAULTS = "faults"
  const val ROUTE_SENSOR_DETAIL = "sensor/{sensorId}"
  const val ROUTE_FAULT_DETAIL = "fault/{faultCode}"

  fun sensorDetail(sensorId: String) = "sensor/$sensorId"

  fun faultDetail(faultCode: String) = "fault/$faultCode"
}

private data class TopNavItem(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: AutoElectricsViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()

      CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        AutoElectricsTheme(darkTheme = uiState.isDarkTheme) {
          AutoElectricsApp(viewModel = viewModel)
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AutoElectricsApp(viewModel: AutoElectricsViewModel) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route ?: AppRoutes.ROUTE_HOME
  var wiringSubTab by rememberSaveable { mutableIntStateOf(0) }

  val navItems =
    listOf(
      TopNavItem(
        route = AppRoutes.ROUTE_HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home",
      ),
      TopNavItem(
        route = AppRoutes.ROUTE_WIRING,
        labelRes = R.string.nav_wiring,
        selectedIcon = Icons.Rounded.Cable,
        unselectedIcon = Icons.Outlined.Cable,
        testTag = "nav_wiring",
      ),
      TopNavItem(
        route = AppRoutes.ROUTE_SENSORS,
        labelRes = R.string.nav_sensors,
        selectedIcon = Icons.Rounded.Sensors,
        unselectedIcon = Icons.Outlined.Sensors,
        testTag = "nav_sensors",
      ),
      TopNavItem(
        route = AppRoutes.ROUTE_FAULTS,
        labelRes = R.string.nav_faults,
        selectedIcon = Icons.Rounded.Memory,
        unselectedIcon = Icons.Outlined.Memory,
        testTag = "nav_faults",
      ),
    )

  val isTopLevel = currentRoute in navItems.map { it.route }

  fun navigateTopLevel(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      topBar = {
        if (isTopLevel) {
          CenterAlignedTopAppBar(
            title = {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Rounded.ElectricBolt,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                )
                Text(
                  text = stringResource(id = R.string.app_name),
                  style = MaterialTheme.typography.titleLarge,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(start = 6.dp),
                )
              }
            },
            actions = {
              IconButton(
                onClick = viewModel::toggleTheme,
                modifier = Modifier.testTag("theme_toggle_button"),
              ) {
                Icon(
                  imageVector =
                    if (uiState.isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                  contentDescription =
                    if (uiState.isDarkTheme) "تفعيل الوضع النهاري" else "تفعيل الوضع الليلي",
                  tint = MaterialTheme.colorScheme.primary,
                )
              }
            },
            colors =
              TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.surface,
              ),
          )
        }
      },
      bottomBar = {
        if (isTopLevel && !useNavRail) {
          NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
            navItems.forEach { item ->
              val selected = currentRoute == item.route
              val label = stringResource(id = item.labelRes)
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(text = label, maxLines = 1) },
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (isTopLevel && useNavRail) {
          NavigationRail(
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxHeight(),
          ) {
            navItems.forEach { item ->
              val selected = currentRoute == item.route
              val label = stringResource(id = item.labelRes)
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(item.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                    contentDescription = label,
                  )
                },
                label = { Text(text = label, maxLines = 1) },
                modifier = Modifier.testTag(item.testTag),
              )
            }
          }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
          NavHost(
            navController = navController,
            startDestination = AppRoutes.ROUTE_HOME,
            modifier = Modifier.fillMaxSize().widthIn(max = 840.dp),
          ) {
            composable(AppRoutes.ROUTE_HOME) {
              HomeScreen(
                uiState = uiState,
                onSearchQueryChange = viewModel::updateHomeSearch,
                onNavigateToWiring = { tab ->
                  wiringSubTab = tab
                  navigateTopLevel(AppRoutes.ROUTE_WIRING)
                },
                onNavigateToSensors = { navigateTopLevel(AppRoutes.ROUTE_SENSORS) },
                onNavigateToFaults = { navigateTopLevel(AppRoutes.ROUTE_FAULTS) },
                onOpenSensor = { id -> navController.navigate(AppRoutes.sensorDetail(id)) },
                onOpenFault = { code -> navController.navigate(AppRoutes.faultDetail(code)) },
              )
            }

            composable(AppRoutes.ROUTE_WIRING) {
              WiringScreen(
                uiState = uiState,
                selectedSubTab = wiringSubTab,
                onSelectSubTab = { wiringSubTab = it },
                onSelectRelayPin = viewModel::selectRelayPin,
                onSystemVoltageChange = viewModel::setCalcSystemVoltage,
                onCurrentAmpsChange = viewModel::setCalcCurrentAmps,
                onWireLengthChange = viewModel::setCalcWireLength,
              )
            }

            composable(AppRoutes.ROUTE_SENSORS) {
              SensorsScreen(
                sensors = uiState.filteredSensors,
                searchQuery = uiState.sensorSearchQuery,
                selectedCategory = uiState.selectedSensorCategory,
                bookmarkedIds = uiState.bookmarkedSensorIds,
                showBookmarksOnly = uiState.showBookmarksOnly,
                onSearchQueryChange = viewModel::updateSensorSearch,
                onSelectCategory = viewModel::selectSensorCategory,
                onToggleBookmarksFilter = viewModel::toggleBookmarksFilter,
                onToggleBookmark = viewModel::toggleSensorBookmark,
                onOpenSensor = { id -> navController.navigate(AppRoutes.sensorDetail(id)) },
              )
            }

            composable(AppRoutes.ROUTE_FAULTS) {
              FaultsScreen(
                faults = uiState.filteredFaults,
                searchQuery = uiState.faultSearchQuery,
                selectedCategory = uiState.selectedFaultCategory,
                bookmarkedCodes = uiState.bookmarkedFaultCodes,
                showBookmarksOnly = uiState.showBookmarksOnly,
                onSearchQueryChange = viewModel::updateFaultSearch,
                onSelectCategory = viewModel::selectFaultCategory,
                onToggleBookmarksFilter = viewModel::toggleBookmarksFilter,
                onToggleBookmark = viewModel::toggleFaultBookmark,
                onOpenFault = { code -> navController.navigate(AppRoutes.faultDetail(code)) },
              )
            }

            composable(
              route = AppRoutes.ROUTE_SENSOR_DETAIL,
              arguments = listOf(navArgument("sensorId") { type = NavType.StringType }),
            ) { entry ->
              val sensorId = entry.arguments?.getString("sensorId").orEmpty()
              val sensor = viewModel.getSensorById(sensorId)
              if (sensor != null) {
                SensorDetailScreen(
                  sensor = sensor,
                  isBookmarked = sensor.id in uiState.bookmarkedSensorIds,
                  onBack = { navController.popBackStack() },
                  onToggleBookmark = { viewModel.toggleSensorBookmark(sensor.id) },
                  onOpenFault = { code -> navController.navigate(AppRoutes.faultDetail(code)) },
                )
              }
            }

            composable(
              route = AppRoutes.ROUTE_FAULT_DETAIL,
              arguments = listOf(navArgument("faultCode") { type = NavType.StringType }),
            ) { entry ->
              val code = entry.arguments?.getString("faultCode").orEmpty()
              val fault = viewModel.getFaultByCode(code)
              if (fault != null) {
                FaultDetailScreen(
                  fault = fault,
                  isBookmarked = fault.code in uiState.bookmarkedFaultCodes,
                  onBack = { navController.popBackStack() },
                  onToggleBookmark = { viewModel.toggleFaultBookmark(fault.code) },
                  onOpenSensor = { id -> navController.navigate(AppRoutes.sensorDetail(id)) },
                )
              }
            }
          }
        }
      }
    }
  }
}
