# Sonamarg: J&K Snow Safety

Android winter-travel companion built with Kotlin, Jetpack Compose, Material 3, Hilt, and Room.

## Build

Requires JDK 17 and Android SDK Platform 36.

```sh
./gradlew :app:assembleDebug
```

## Screens

- **Alerts:** direct links to official IMD, J&K Traffic Police, and NDMA resources. This release does not ingest or push official alerts.
- **Weather:** five-day forecast for a Sonamarg-area grid point from Open-Meteo. The forecast is a model estimate, not an official warning or a road-status check.
- **SOS and Numbers:** opens the phone dialer for India's 112 emergency number and the Sonamarg Police Station number listed by J&K Police.
- **Checklist:** locally saved pre-travel reminders; checked state is stored in Room and works offline.
- **First Aid:** limited cold-weather information attributed to WHO; not a diagnosis or a substitute for medical care.
- **Settings:** locally persisted dark-theme preference.
- **About:** provider and government source links and product limitations.

## Safety and data limitations

- IMD's documented API endpoints require credentials in this environment (unauthenticated requests returned HTTP 401). The app links to the official IMD site instead of scraping or claiming to deliver its alerts.
- The weather service is Open-Meteo, not IMD. The free API is restricted to non-commercial use; commercial distribution requires a suitable licensed plan.
- Emergency contacts are displayed with their official source. The 112 action opens the dialer and does not place a call automatically or transmit location.
- This app is not a government service, emergency-response system, road-closure authority, or medically reviewed product.
- No custom app icon was supplied; no replacement icon has been invented.

## Verified source links

- India Meteorological Department, Srinagar: <https://mausam.imd.gov.in/srinagar/index.php>
- J&K Traffic Police: <https://trafficpolice.jk.gov.in/>
- J&K Police station directory: <https://www.jkpolice.gov.in/Police-Stations>
- India's Emergency Response Support System: <https://lb.erss.in/>
- National Disaster Management Authority avalanche awareness: <https://ndma.gov.in/en/avalanche>
- World Health Organization cold-weather guidance: <https://www.who.int/westernpacific/news/item/30-11-2026-how-to-safeguard-your-health-during-winter---indoors-and-outdoors>
- Open-Meteo API documentation and attribution: <https://open-meteo.com/en/docs>
