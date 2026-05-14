# Hasiru-Usiru

Kotlin Android app for the **Android App Development using GenAI** project idea.

Hasiru-Usiru is a community-driven green audit app. Citizens can tag trees, mark empty pits, see a mock oxygen score, and read a Kannada native species guide.

## Features

- Google Map screen for location tagging
- Tree marker and empty pit marker flow
- Marker clustering for saved trees
- Room database for offline saved tags
- Optional Firebase Firestore upload
- Mock GenAI species identification
- Dynamic oxygen score
- Kannada guide for Neem, Honge, and Peepal

## Open In Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose this folder:

   `C:\Users\DELL\Documents\Codex\2026-04-29\android-app-development-using-genai-hasiru`

4. Wait for Gradle sync.
5. Open `app/src/main/res/values/strings.xml`.
6. Replace:

   `PASTE_YOUR_GOOGLE_MAPS_API_KEY_HERE`

   with your real Google Maps API key.

7. Run the app on an emulator or Android phone.

## Firebase Setup Optional

The app can run without Firebase for college demo use because Room stores data offline.

To enable Firebase sharing:

1. Create a Firebase project.
2. Add Android app package:

   `com.example.hasiruusiru`

3. Download `google-services.json`.
4. Put it inside the `app/` folder.
5. Add the Google Services Gradle plugin if your teacher requires live Firebase sync.

## Important Files

- `MainActivity.kt`: Home dashboard
- `MapActivity.kt`: Google Map, tap location, marker clustering
- `AddTreeActivity.kt`: Save tree or empty pit
- `OxygenScoreActivity.kt`: Dynamic oxygen score
- `SpeciesGuideActivity.kt`: Kannada species guide
- `TreeTag.kt`: Room entity
- `TreeDao.kt`: Room DAO
- `OxygenCalculator.kt`: Mock oxygen formula
- `MockSpeciesIdentifier.kt`: Simulated GenAI species identification

## Oxygen Formula

```kotlin
Tree Girth x Species Factor = Oxygen Score
```

Species factors:

- Neem: 1.5
- Honge: 1.7
- Peepal: 2.0

