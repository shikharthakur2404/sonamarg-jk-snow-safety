package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.Canvas
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItem
import com.shikharthakur2404.sonamarg.jksafety.data.weather.ForecastDay
import com.shikharthakur2404.sonamarg.jksafety.data.weather.WeatherForecast
import com.shikharthakur2404.sonamarg.jksafety.data.weather.weatherDescription
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val IMD_URL = "https://mausam.imd.gov.in/srinagar/index.php"
private const val TRAFFIC_URL = "https://trafficpolice.jk.gov.in/"
private const val NDMA_AVALANCHE_URL = "https://ndma.gov.in/en/avalanche"
private const val ERSS_URL = "https://lb.erss.in/"
private const val JK_POLICE_STATIONS_URL = "https://www.jkpolice.gov.in/Police-Stations"
private const val WHO_COLD_WEATHER_URL =
    "https://www.who.int/westernpacific/news/item/30-11-2026-how-to-safeguard-your-health-during-winter---indoors-and-outdoors"
private const val OPEN_METEO_URL = "https://open-meteo.com/en/docs"

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    PageColumn {
        Spacer(Modifier.height(56.dp))
        Text("Sonamarg", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        Text(
            "A winter travel companion for J&K",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "Check the forecast, prepare before you travel, and keep verified help close.",
            style = MaterialTheme.typography.bodyLarge,
        )
        SourceNote(
            "Forecasts are not official warnings. Always check current government advisories; this app does not dispatch rescue services.",
        )
        Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
            Text("Continue")
        }
    }
}

@Composable
fun AlertsScreen() {
    PageColumn {
        Text("Check before you travel", style = MaterialTheme.typography.headlineSmall)
        Text(
            "No official live alert feed is connected in this version. Check the issuing agency directly for current warnings and road status.",
            style = MaterialTheme.typography.bodyLarge,
        )
        SourceLink(
            title = "IMD Srinagar",
            detail = "Official weather forecasts and warnings for Jammu & Kashmir",
            url = IMD_URL,
        )
        SourceLink(
            title = "J&K Traffic Police",
            detail = "Official traffic advisories and road movement updates",
            url = TRAFFIC_URL,
        )
        SourceLink(
            title = "NDMA avalanche awareness",
            detail = "Government of India avalanche safety resources",
            url = NDMA_AVALANCHE_URL,
        )
        SourceNote(
            "Weather and road conditions can change quickly. A forecast here or elsewhere does not confirm that a road is open or safe.",
        )
    }
}

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(viewModel) {
        viewModel.refresh()
    }

    PageColumn {
        Text("Sonamarg forecast", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Approximate model forecast for Sonamarg. Not a station observation or an official warning.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary,
        )
        when (val weather = state) {
            WeatherUiState.Loading -> {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                Text("Loading forecast…", style = MaterialTheme.typography.bodyMedium)
            }
            is WeatherUiState.Failed -> {
                Text(weather.message, color = MaterialTheme.colorScheme.error)
                OutlinedButton(
                    onClick = viewModel::refresh,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Try again")
                }
                SourceLink(
                    title = "Open official IMD forecast",
                    detail = "Check the regional forecast and warnings directly",
                    url = IMD_URL,
                )
            }
            is WeatherUiState.Loaded -> WeatherContent(
                forecast = weather.forecast,
                onRefresh = viewModel::refresh,
            )
        }
        SourceNote(
            "Forecast by Open-Meteo for a Sonamarg-area grid point. It can differ from local conditions and is not an alert. Check IMD and traffic authorities before travelling.",
        )
    }
}

@Composable
private fun WeatherContent(
    forecast: WeatherForecast,
    onRefresh: () -> Unit,
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxWidth()) {
            val gridColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.06f)
            Canvas(modifier = Modifier.matchParentSize()) {
                val step = 32.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawLine(gridColor, Offset(x, 0f), Offset(x, size.height))
                    x += step
                }
                var y = 0f
                while (y < size.height) {
                    drawLine(gridColor, Offset(0f, y), Offset(size.width, y))
                    y += step
                }
            }
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.material3.Icon(
                        Icons.Default.Cloud,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Sonamarg · 2,681 m", style = MaterialTheme.typography.titleMedium)
                }
                Text(
                    temperature(forecast.currentTemperature),
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                    weatherDescription(forecast.weatherCode),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                    "Feels like ${temperature(forecast.apparentTemperature)}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Text("Humidity ${forecast.humidityPercent}%")
                    Text("Wind ${forecast.windSpeedKmh.toInt()} km/h")
                }
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Next five days", style = MaterialTheme.typography.titleLarge)
        TextButtonAction("Refresh", onRefresh)
    }
    forecast.days.forEach { day ->
        ForecastDayRow(day)
    }
    Text(
        "Updated ${SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(forecast.fetchedAtEpochMillis))} local time",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.secondary,
    )
    SourceLink(
        title = "Weather source: Open-Meteo",
        detail = "Forecast provider documentation and attribution",
        url = OPEN_METEO_URL,
    )
    SourceLink(
        title = "Official IMD forecast and warnings",
        detail = "Check the regional forecast and official advisories",
        url = IMD_URL,
    )
}

@Composable
private fun ForecastDayRow(day: ForecastDay) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.medium,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(dayLabel(day.date), style = MaterialTheme.typography.titleMedium)
                Text(weatherDescription(day.weatherCode), style = MaterialTheme.typography.bodyMedium)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "${temperature(day.maximumCelsius)} / ${temperature(day.minimumCelsius)}",
                    style = MaterialTheme.typography.titleSmall,
                )
                Text(
                    if (day.snowfallCm >= 0.1) {
                        "Snow ${day.snowfallCm.pretty()} cm · ${day.precipitationChance}% precip."
                    } else {
                        "${day.precipitationChance}% precipitation"
                    },
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}

@Composable
fun SosScreen() {
    PageColumn {
        Text("Need urgent help?", style = MaterialTheme.typography.headlineSmall)
        Text(
            "For an emergency in India, call 112. The button opens your phone dialer; you choose whether to place the call.",
            style = MaterialTheme.typography.bodyLarge,
        )
        DialButton(number = "112", label = "Call emergency helpline")
        SourceLink(
            title = "ERSS India",
            detail = "Official Emergency Response Support System information",
            url = ERSS_URL,
        )
        Text("Local police", style = MaterialTheme.typography.titleLarge)
        Text(
            "Sonamarg Police Station · 0194-2417242",
            style = MaterialTheme.typography.bodyLarge,
        )
        DialButton(number = "01942417242", label = "Call Sonamarg Police Station")
        SourceLink(
            title = "Verify police directory",
            detail = "J&K Police official station directory",
            url = JK_POLICE_STATIONS_URL,
        )
        SourceNote(
            "Phone service may be unavailable in remote areas. This app does not send your location or contact responders for you.",
        )
    }
}

@Composable
fun ChecklistScreen(viewModel: ChecklistViewModel = hiltViewModel()) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    val completeCount = items.count(ChecklistItem::checked)

    PageColumn {
        Text("Before you leave", style = MaterialTheme.typography.headlineSmall)
        Text(
            "A short planning reminder. Checking every item does not guarantee safe travel.",
            style = MaterialTheme.typography.bodyMedium,
        )
        if (items.isNotEmpty()) {
            Text(
                "$completeCount of ${items.size} complete",
                style = MaterialTheme.typography.titleMedium,
            )
            LinearProgressIndicator(
                progress = { completeCount.toFloat() / items.size },
                modifier = Modifier.fillMaxWidth(),
            )
        } else {
            CircularProgressIndicator()
        }
        items.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { viewModel.setChecked(item, !item.checked) }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = item.checked,
                    onCheckedChange = { viewModel.setChecked(item, it) },
                )
                Text(
                    item.title,
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        }
        SourceLink(
            title = "Check official road advisories",
            detail = "J&K Traffic Police",
            url = TRAFFIC_URL,
        )
    }
}

@Composable
fun FirstAidScreen() {
    PageColumn {
        Text("Cold-weather first aid", style = MaterialTheme.typography.headlineSmall)
        SourceNote(
            "General information only—not a diagnosis or a substitute for professional care. In an emergency, call 112.",
        )
        Text("Possible hypothermia", style = MaterialTheme.typography.titleLarge)
        Text(
            "Warning signs can include persistent shivering, cold or pale skin, confusion, slurred speech, slow breathing, or unusual tiredness.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text("While help is arranged", style = MaterialTheme.typography.titleLarge)
        Text(
            "If it is safe, move the person to a warm, sheltered place. Replace wet clothing with dry layers and seek medical attention.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text(
            "For suspected frostbite, do not rub the skin or use snow on the affected area. Get professional medical help.",
            style = MaterialTheme.typography.bodyLarge,
        )
        DialButton(number = "112", label = "Call emergency helpline")
        SourceLink(
            title = "WHO cold-weather guidance",
            detail = "Read the source advice and warning signs",
            url = WHO_COLD_WEATHER_URL,
        )
    }
}

@Composable
fun NumbersScreen() {
    PageColumn {
        Text("Emergency numbers", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Confirm availability with the official agency. Calling requires phone service.",
            style = MaterialTheme.typography.bodyMedium,
        )
        NumberEntry(
            label = "India emergency response",
            number = "112",
            source = "Emergency Response Support System",
        )
        NumberEntry(
            label = "Sonamarg Police Station",
            number = "0194-2417242",
            source = "J&K Police station directory",
        )
        SourceLink(
            title = "Open J&K Police directory",
            detail = "Verify local station contact details",
            url = JK_POLICE_STATIONS_URL,
        )
        SourceLink(
            title = "Open ERSS India",
            detail = "Official details about emergency number 112",
            url = ERSS_URL,
        )
    }
}

@Composable
fun SettingsScreen(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onFirstAidClick: () -> Unit,
    onNumbersClick: () -> Unit,
    onAboutClick: () -> Unit,
) {
    PageColumn {
        Text("Settings", style = MaterialTheme.typography.headlineSmall)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Dark theme", style = MaterialTheme.typography.titleMedium)
                Text("Use a darker display in low light", style = MaterialTheme.typography.bodyMedium)
            }
            Switch(checked = darkMode, onCheckedChange = onDarkModeChange)
        }
        OutlinedButton(onClick = onNumbersClick, modifier = Modifier.fillMaxWidth()) {
            Text("Emergency numbers")
        }
        OutlinedButton(onClick = onFirstAidClick, modifier = Modifier.fillMaxWidth()) {
            Text("Cold-weather first aid")
        }
        OutlinedButton(onClick = onAboutClick, modifier = Modifier.fillMaxWidth()) {
            Text("About and sources")
        }
    }
}

@Composable
fun AboutScreen() {
    PageColumn {
        Text("About this app", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Sonamarg: J&K Snow Safety is an independent travel companion. It is not a government service, emergency-response system, or source of official warnings.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Text("Data and guidance sources", style = MaterialTheme.typography.titleLarge)
        SourceLink("India Meteorological Department", "Regional forecast and official warnings", IMD_URL)
        SourceLink("J&K Traffic Police", "Road and traffic advisories", TRAFFIC_URL)
        SourceLink("J&K Police", "Official police station directory", JK_POLICE_STATIONS_URL)
        SourceLink("Emergency Response Support System", "Pan-India emergency number information", ERSS_URL)
        SourceLink("NDMA", "Avalanche safety awareness", NDMA_AVALANCHE_URL)
        SourceLink("World Health Organization", "Cold-weather health guidance", WHO_COLD_WEATHER_URL)
        SourceLink(
            "Open-Meteo",
            "Forecast provider documentation and attribution",
            OPEN_METEO_URL,
        )
        SourceNote(
            "The in-app forecast is a third-party model estimate for Sonamarg coordinates. It does not replace official warnings, local instructions, or professional medical advice. Open-Meteo's free API is for non-commercial use; commercial distribution requires a suitable licensed plan.",
        )
    }
}

@Composable
private fun NumberEntry(label: String, number: String, source: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(label, style = MaterialTheme.typography.titleMedium)
            Text(number, style = MaterialTheme.typography.headlineSmall)
            Text(source, style = MaterialTheme.typography.bodyMedium)
            DialButton(number, "Call $label")
        }
    }
}

@Composable
private fun DialButton(number: String, label: String) {
    val context = LocalContext.current
    Button(
        onClick = {
            try {
                context.startActivity(
                    Intent(Intent.ACTION_DIAL, "tel:$number".toUri()),
                )
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(context, "No phone app is available.", Toast.LENGTH_LONG).show()
            }
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        androidx.compose.material3.Icon(Icons.Default.Call, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}

@Composable
private fun SourceLink(
    title: String,
    detail: String,
    url: String,
) {
    val context = LocalContext.current
    OutlinedButton(
        onClick = {
            try {
                context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(context, "No browser is available.", Toast.LENGTH_LONG).show()
            }
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.weight(1f).padding(vertical = 4.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(detail, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.width(8.dp))
        androidx.compose.material3.Icon(
            Icons.AutoMirrored.Filled.OpenInNew,
            contentDescription = "Open $title",
        )
    }
}

@Composable
private fun SourceNote(text: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium,
    ) {
        Text(
            text,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    }
}

@Composable
private fun PageColumn(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = content,
    )
}

@Composable
private fun TextButtonAction(label: String, onClick: () -> Unit) {
    androidx.compose.material3.TextButton(onClick = onClick) {
        Text(label)
    }
}

private fun temperature(celsius: Double): String =
    String.format(Locale.getDefault(), "%.1f°C", celsius)

private fun Double.pretty(): String =
    String.format(Locale.getDefault(), "%.1f", this)

private fun dayLabel(isoDate: String): String {
    if (isoDate.length < 10) return isoDate
    val month = when (isoDate.substring(5, 7)) {
        "01" -> "Jan"
        "02" -> "Feb"
        "03" -> "Mar"
        "04" -> "Apr"
        "05" -> "May"
        "06" -> "Jun"
        "07" -> "Jul"
        "08" -> "Aug"
        "09" -> "Sep"
        "10" -> "Oct"
        "11" -> "Nov"
        "12" -> "Dec"
        else -> return isoDate
    }
    return "${isoDate.substring(8, 10)} $month"
}
