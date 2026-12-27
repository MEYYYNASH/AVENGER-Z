# AVENGER SHOP — Android App

Native Kotlin + Jetpack Compose Android storefront for **AVENGER SHOP**, rewritten from the original web storefront while preserving all catalog items, bilingual support, dual currency, and checkout flows.

## Features
- **18 Architectural Garments**: 4 heavyweight hoodies and 14 shirts/tees with GSM specs, fit notes, ratings, color swatches, and size selection (`S`, `M`, `L`, `XL`).
- **Bilingual English & Khmer (`EN` / `ខ្មែរ`)**: Full UI and catalog translation using bundled `Space Grotesk`, `Inter`, `JetBrains Mono`, and `Kantumruy Pro` fonts.
- **Dual Currency (`$ USD` / `៛ KHR`)**: Instant conversion (`1 USD = 4,100 ៛`, rounded to nearest 100 ៛).
- **Light & Dark Themes**: Warm architectural off-white (`#F7F6F3`) and deep obsidian (`#0A0A0B`) palettes with `#E1232E` KHQR accent.
- **Shopping Bag & Promo Codes**: Persistent cart via DataStore Preferences, free-delivery progress bar (`$75` threshold), quantity steppers, and promo codes (`AVENGER10`, `KROMA10`, `KHQR5`).
- **Bakong KHQR & 3D Card Checkout**: Dynamic EMVCo Bakong-formatted KHQR payload with CRC16-CCITT-FALSE checksum, live QR rendering, copy-to-clipboard, save-to-gallery PNG export, 3-minute countdown timer, interactive 3D-flipping credit/debit card form, and order receipt view (sandbox demo verification).
