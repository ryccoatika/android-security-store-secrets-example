# Android Security: Storing API Keys & Secrets (Companion Repository)

This repository accompanies the article:  
[**Android Security: The Right Way to Protect/Store API Keys and Secrets**](https://medium.com/@ryccoatika/android-security-the-right-way-to-protect-store-api-keys-and-secrets-65cf64601afb)

The article explains **common mistakes developers make when storing secrets in Android apps**, why these approaches are insecure, and what safer alternatives look like.  
This repository contains **practical examples** of each storage method so you can follow along, test, and even try reverse-engineering yourself.

---

## 📖 Contents

Each module demonstrates one storage method from the article:

- **Plain Text** – Hardcoded secrets in Kotlin/Java code.
- **BuildConfig** – API keys stored in Gradle `buildConfigField`.
- **Encrypted Text** – Secrets encrypted but with decryption logic inside the client.
- **JNI (Plain Text)** – Secrets stored in native `.so` libraries.
- **JNI (Encrypted)** – Secrets obfuscated with simple XOR/AES inside JNI.
- **Remote Config** – Secrets fetched from Firebase/remote API.

⚠️ **Disclaimer**:  
These examples are intentionally insecure. **Do not use them in production**.  
They exist purely for learning, testing, and reverse-engineering practice.

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest stable)
- Android SDK + emulator or a physical device
- Basic reverse-engineering tools (optional, for testing extraction):
    - [JADX](https://github.com/skylot/jadx)
    - [apktool](https://ibotpeaches.github.io/Apktool/)
    - [Frida](https://frida.re/)

### Build & Run
1. Clone this repo:
   ```bash
   git clone https://github.com/ryccoatika/android-security-store-secrets-example.git
   cd android-security-store-secrets-example
   ```
2. Open in Android Studio.
3. Select a demo module (e.g., PlainTextSecrets) and run it on an emulator/device.

---

## 🧪 Try Reverse-Engineering

Each demo is designed to be broken.
You can practice extracting secrets using:

- **Static analysis** → decompile APKs with JADX/apktool.
- **Dynamic analysis** → hook functions with Frida.
- **Native analysis** → inspect .so files with strings, Ghidra, or IDA.

---

## ✅ Recommended Secure Approach

This repo shows what not to do.
For real-world apps, follow the architecture outlined in the article:
- Never embed permanent secrets in the client.
- Use per-device keys from AndroidKeyStore + attestation.
- Let the backend manage master secrets in a secure KMS.
- Issue short-lived tokens to clients.
- Plan for rotation, revocation, and monitoring.
