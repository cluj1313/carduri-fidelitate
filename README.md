# Carduri – Android Widget Prototype

Minimal native Android App Widget prototype for testing on a Xiaomi REDMI Note 15 with HyperOS.

## Prototype scope

- Two fixed-height card rows: Loyalty and Bank.
- One mock card is displayed in each row.
- Tap a row to advance to the next mock card in that category.
- No horizontal swipe implementation is claimed or included. The Android widget interaction model is constrained by RemoteViews and launcher behavior.
- No real card numbers, PINs, CVCs, QR codes, or barcodes are stored or displayed.

## Build

GitHub Actions runs the Gradle assembleDebug task on pushes to the prototype branch and uploads the APK as an artifact.

## Safety

This is a UI and interaction prototype only. Do not enter real payment or loyalty credentials. It does not implement encrypted credential storage, biometric authentication, or secure reveal flows.
