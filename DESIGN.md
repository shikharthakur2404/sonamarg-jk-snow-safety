# Design system

<!-- impeccable:design-world 1 -->

## Direction

An operational winter field guide: a restrained, high-contrast Material 3 interface, with a faint measured grid behind the forecast summary. The grid nods to a gridded type specimen but remains subordinate to legibility and standard Android controls.

## Use scene

Visitors may check conditions on a phone outdoors in winter. Keep key actions large, information scannable, and labels readable in bright daylight and low light.

## Color

- Primary: alpine green; use for primary actions and selected navigation.
- Surface: cool near-white in light mode and Material 3 dynamic dark surfaces in dark mode.
- Secondary: slate blue-gray for supporting information.
- Tertiary: amber for caution and forecast details; do not use it to imply an authority-issued severity.
- Error: Material 3 error role.

## Type and spacing

Use the Material 3 system type scale and Android system font. Keep content aligned to a regular spacing grid: 8 dp base increments, 16 dp section gaps, and 20 dp compact-screen page insets.

## Components and behavior

- Use Material 3 top app bar, bottom navigation on compact layouts, and navigation rail on expanded layouts.
- Respect Android system Back; keep touch actions at standard Material minimum targets.
- Show source, data status, and limitations next to safety-relevant information.
- Use room-persisted checklist state and dark-theme preference.
- Keep emergency calls user-initiated through the system dialer; never auto-call or transmit location.
- Preserve visible loading and retryable error states for the weather request.

## Accessibility and adaptation

Use semantic Material controls, system-scalable text, high-contrast theme roles, and layouts that switch to a navigation rail on wide displays. The app icon and brand assets remain undecided because none were supplied.
