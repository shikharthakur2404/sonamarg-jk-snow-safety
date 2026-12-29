# Product

<!-- impeccable:product-schema 1 -->

## Platform
android

## Users
Working assumption: people planning or making a winter visit to Sonamarg who need a quick way to check conditions, prepare, and find help.

## Product Purpose
Working assumption: provide a practical, safety-oriented companion for winter travel in Sonamarg. Success means helping visitors find current conditions and authoritative guidance, prepare before travel, and reach emergency help without presenting the app as a rescue service.

## Positioning
Undecided. No unique product claim has been approved.

## Operating Context
The requested Android app includes Splash, Alerts, Weather, SOS, Checklists, First Aid, Numbers, Settings, and About screens. Visitors may have limited connectivity while travelling; important contact information and checklists should remain available offline.

## Capabilities and Constraints
- Confirmed: Kotlin, Jetpack Compose with Material 3, min SDK 24, Hilt, Room, and MVVM with repositories.
- Confirmed: display name "Sonamarg: J&K Snow Safety" and application ID `com.shikharthakur2404.sonamarg.jksafety`.
- Confirmed: do not invent alert-feed URLs, emergency contacts, medical approval, or app-icon assets.
- The documented IMD API endpoints returned HTTP 401 without credentials in this environment. Prefer clearly attributed official source links over implying an authenticated official live feed.
- Any third-party forecast must be labeled as non-authoritative; official warnings and road advisories must link to their issuing agencies.
- This project has no approved medical review, emergency-response integration, or authority to dispatch help.

## Brand Commitments
Use the confirmed display name. No logo, icon, colors, or other visual brand assets were supplied.

## Evidence on Hand
- Current project brief and compiling Android skeleton.
- Official J&K Police directory lists Sonamarg Police Station at 0194-2417242: https://www.jkpolice.gov.in/Police-Stations
- India's official ERSS describes 112 as the pan-India emergency number: https://lb.erss.in/
- IMD public API reference: https://api.imd.gov.in/public/api_reference.html
- IMD Srinagar Meteorological Centre: https://mausam.imd.gov.in/srinagar/index.php
- J&K Traffic Police: https://trafficpolice.jk.gov.in/
- NDMA avalanche awareness: https://ndma.gov.in/en/avalanche
- WHO cold-weather and hypothermia advice: https://www.who.int/westernpacific/news/item/30-11-2026-how-to-safeguard-your-health-during-winter---indoors-and-outdoors

## Product Principles
- Put verified, actionable help ahead of decorative or speculative content.
- Identify the source and freshness of time-sensitive information.
- Be useful offline for saved checklists and verified phone numbers.
- Keep advice conservative, sourced, and explicit about its limits.

## Open Decisions
- Whether the app will be distributed commercially; this affects permissible weather-data providers.
- Whether IMD or another issuing authority will provide credentials or a public, supported alert feed.
- Whether a qualified local organization will review first-aid and snow-safety content.
- Final branding and app-icon assets.
