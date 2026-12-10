# Offscan 📄

### A Simple, Lightweight Android Document Scanner

Offscan is an Android document-scanning application built with Kotlin that makes it easy to scan physical documents and save them as PDF files.

Designed with simplicity in mind, Offscan provides a straightforward scanning experience using Google's ML Kit Document Scanner and Android's native file-saving capabilities.

---

## ✨ Features

- **Document Scanning:** Scan physical documents using Google's ML Kit Document Scanner.
- **Automatic Document Detection:** Detect document boundaries and assist with automatic scanning.
- **Multi-page Scanning:** Scan multiple pages in a single session.
- **PDF Generation:** Generate PDF documents from scanned pages.
- **Flexible File Saving:** Choose your preferred storage location and customize the PDF filename.
- **Simple Interface:** A minimal home screen focused on the scanning experience.
- **No Account Required:** No application account or sign-in is needed.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Kotlin | Primary programming language |
| Android Studio | Development environment |
| Google ML Kit Document Scanner | Document scanning |
| Android Storage Access Framework | PDF file saving |
| AndroidX | Android application support |
| Gradle | Build automation |

## 📱 How It Works

1. Open Offscan.
2. Tap the **Scan Notes** button.
3. The document scanner interface opens.
4. Position your document in the camera view.
5. Scan one or multiple pages.
6. Generate the PDF.
7. Choose a destination folder and filename.
8. Save your scanned document.

## 🏗️ Project Architecture

The application currently follows a simple single-activity architecture.

```text
Offscan/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/offscan/
│   │   │   │       └── MainActivity.kt
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── mipmap/
│   │   │   │   ├── values/
│   │   │   │   └── xml/
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   └── build.gradle.kts
│   │
│   └── proguard-rules.pro
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## ⚙️ Getting Started

### Prerequisites

- Android Studio
- Android SDK
- JDK compatible with the project's Gradle configuration
- An Android device or emulator

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/YOUR_USERNAME/Offscan.git
```

**2. Open the project**

Open the cloned project in Android Studio.

**3. Sync Gradle**

Allow Android Studio to download and configure the required dependencies.

**4. Run the application**

Connect an Android device or start an emulator and click Run.

## 📦 Dependencies

The primary document-scanning dependency is:

```kotlin
implementation(
    "com.google.android.gms:play-services-mlkit-document-scanner:16.0.0"
)
```

Additional AndroidX dependencies support the application's activity, lifecycle and UI components.

## 🎯 Project Goals

Offscan aims to provide a document-scanning experience that prioritizes:

- Simplicity over unnecessary features.
- Reliable document detection.
- Smooth scanning and processing.
- Efficient memory and resource usage.
- Convenient PDF generation and storage.
- Minimal application complexity.

## 🚀 Future Improvements

The project is actively evolving. Planned areas of improvement include:

- Continuous document detection.
- Faster and more responsive automatic capture.
- Improved scanning reliability under different lighting and movement conditions.
- Support for larger multi-page scanning sessions.
- Better error handling and lifecycle management.
- Further optimization of scanning performance.
- Verification and strengthening of offline functionality.

## 🔒 Privacy

Offscan does not currently implement its own cloud storage, user accounts or application backend.

Document scanning is provided through Google's ML Kit Document Scanner integration. Its availability and offline behaviour depend on Google Play services and the scanner components available on the device.

## 🤝 Contributing

Suggestions, bug reports and improvement ideas are welcome.

If you find an issue or have an idea that could improve Offscan, feel free to open an issue or submit a pull request.

## 📄 License

A license has not yet been selected for this project.

---

**Built with Kotlin and Android Studio.**

*Offscan — Scan simply. Save easily.*
