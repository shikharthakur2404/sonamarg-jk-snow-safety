package com.shikharthakur2404.sonamarg.jksafety.data.weather

data class WeatherForecast(
    val currentTemperature: Double,
    val apparentTemperature: Double,
    val humidityPercent: Int,
    val windSpeedKmh: Double,
    val weatherCode: Int,
    val fetchedAtEpochMillis: Long,
    val days: List<ForecastDay>,
)

data class ForecastDay(
    val date: String,
    val minimumCelsius: Double,
    val maximumCelsius: Double,
    val precipitationChance: Int,
    val snowfallCm: Double,
    val weatherCode: Int,
)

fun weatherDescription(code: Int): String = when (code) {
    0 -> "Clear sky"
    1 -> "Mainly clear"
    2 -> "Partly cloudy"
    3 -> "Overcast"
    45, 48 -> "Fog"
    in 51..57 -> "Drizzle"
    in 61..67 -> "Rain"
    in 71..77 -> "Snowfall"
    in 80..82 -> "Rain showers"
    in 85..86 -> "Snow showers"
    95, 96, 99 -> "Thunderstorms"
    else -> "Conditions unavailable"
}
