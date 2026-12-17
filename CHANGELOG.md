# Changelog

## 0.1.0 (Unreleased)

First public release, under the Apache License 2.0.

- A Synqt-branded payment sheet that asks the payer for exactly the details their payment method needs, checks them, sends the payin and shows the next step (open the payment app, QR code, countdown, or how to pay offline).
- The hosted Payment Web App inside the app, or in the browser.
- Typed payin calls: available payment options, create, status, external reference and payment operators.
- An add-on API for SYNQT's card add-on, which PCI DSS compliant merchants can get on request.
- Split into two packages on Maven Central: `com.synqt:synqt-android-ui` (this one: the payment sheet, the Payment Web App and the add-on API) and `com.synqt:synqt-android-core` (the API models and client, with no UI), which this one depends on. Package `com.synqt.sdk` in both.
