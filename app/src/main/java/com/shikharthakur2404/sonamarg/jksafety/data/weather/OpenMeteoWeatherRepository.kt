package com.shikharthakur2404.sonamarg.jksafety.data.weather

import android.net.Uri
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONException
import org.json.JSONObject

class OpenMeteoWeatherRepository @Inject constructor() {
    suspend fun loadForecast(): WeatherForecast = withContext(Dispatchers.IO) {
        val url = buildForecastUrl()
        val connection = (URL(url).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 10_000
            readTimeout = 10_000
            setRequestProperty("Accept", "application/json")
            setRequestProperty("User-Agent", "SonamargSnowSafety/1.0")
        }
        try {
            val responseCode = connection.responseCode
            if (responseCode !in 200..299) {
                throw IOException("Weather service returned HTTP $responseCode.")
            }
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            parseForecast(body)
        } finally {
            connection.disconnect()
        }
    }

    private fun buildForecastUrl(): String = Uri.Builder()
        .scheme("https")
        .authority("api.open-meteo.com")
        .appendPath("v1")
        .appendPath("forecast")
        .appendQueryParameter("latitude", SONAMARG_LATITUDE.toString())
        .appendQueryParameter("longitude", SONAMARG_LONGITUDE.toString())
        .appendQueryParameter(
            "current",
            "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m",
        )
        .appendQueryParameter(
            "daily",
            "temperature_2m_max,temperature_2m_min,precipitation_probability_max,snowfall_sum,weather_code",
        )
        .appendQueryParameter("timezone", "Asia/Kolkata")
        .appendQueryParameter("forecast_days", "5")
        .appendQueryParameter("temperature_unit", "celsius")
        .appendQueryParameter("wind_speed_unit", "kmh")
        .build()
        .toString()

    internal fun parseForecast(body: String): WeatherForecast {
        try {
            val root = JSONObject(body)
            val current = root.getJSONObject("current")
            val daily = root.getJSONObject("daily")
            val dates = daily.getJSONArray("time")
            val days = (0 until dates.length()).map { index ->
                ForecastDay(
                    date = dates.getString(index),
                    minimumCelsius = daily.getJSONArray("temperature_2m_min").getDouble(index),
                    maximumCelsius = daily.getJSONArray("temperature_2m_max").getDouble(index),
                    precipitationChance = daily.getJSONArray("precipitation_probability_max")
                        .getInt(index),
                    snowfallCm = daily.getJSONArray("snowfall_sum").getDouble(index),
                    weatherCode = daily.getJSONArray("weather_code").getInt(index),
                )
            }
            if (days.isEmpty()) throw IOException("Weather service returned no daily forecast.")

            return WeatherForecast(
                currentTemperature = current.getDouble("temperature_2m"),
                apparentTemperature = current.getDouble("apparent_temperature"),
                humidityPercent = current.getInt("relative_humidity_2m"),
                windSpeedKmh = current.getDouble("wind_speed_10m"),
                weatherCode = current.getInt("weather_code"),
                fetchedAtEpochMillis = System.currentTimeMillis(),
                days = days,
            )
        } catch (exception: JSONException) {
            throw IOException("Weather service returned unreadable forecast data.", exception)
        }
    }

    private companion object {
        const val SONAMARG_LATITUDE = 34.3037
        const val SONAMARG_LONGITUDE = 75.29816
    }
}
