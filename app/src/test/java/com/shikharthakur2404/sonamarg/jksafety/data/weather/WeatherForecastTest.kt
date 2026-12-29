package com.shikharthakur2404.sonamarg.jksafety.data.weather

import org.junit.Assert.assertEquals
import org.junit.Test

class WeatherForecastTest {
    @Test
    fun mapsSnowAndThunderstormCodesToReadableConditions() {
        assertEquals("Snowfall", weatherDescription(71))
        assertEquals("Snow showers", weatherDescription(85))
        assertEquals("Thunderstorms", weatherDescription(95))
    }

    @Test
    fun unknownWeatherCodeDoesNotClaimACondition() {
        assertEquals("Conditions unavailable", weatherDescription(100))
    }
}
