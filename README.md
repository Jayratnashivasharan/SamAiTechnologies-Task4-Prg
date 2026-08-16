# Quote App (Random Quote Generator)

A polished, Material-Design Android app built with **Java + XML**.

## Features implemented
- ✅ Displays a random quote on screen (15 built-in quotes)
- ✅ "New Quote" button — cycles to a new random quote (never repeats the same one twice in a row), with a smooth fade/slide animation
- ✅ Shows the author name for each quote
- ✅ Share feature — sends the quote + author via any installed app (WhatsApp, SMS, Email, etc.) using an Android share intent
- ✅ Clean, professional UI: gradient background, rounded elevated quote card, pill-shaped button, circular share button

## How to open in Android Studio
1. Download and unzip `QuoteApp.zip`.
2. Open **Android Studio** → **File → Open** → select the unzipped `QuoteApp` folder.
3. Let Gradle sync (it will download dependencies automatically — needs internet on first sync).
4. Click **Run ▶** with an emulator or physical device (minSdk 24 / Android 7.0+).

## Project structure
```
QuoteApp/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/quoteapp/
│       │   ├── MainActivity.java   # core logic: random selection, animation, share intent
│       │   └── Quote.java          # simple model class (text + author)
│       └── res/
│           ├── layout/activity_main.xml   # UI layout (ConstraintLayout + CardView)
│           ├── drawable/                  # gradients, buttons, icons
│           ├── values/colors.xml
│           ├── values/strings.xml
│           └── values/themes.xml
├── build.gradle
└── settings.gradle
```

## Customizing
- **Add more quotes**: edit the `setupQuotes()` method in `MainActivity.java` and add more `quoteList.add(new Quote("...", "Author"));` lines.
- **Change colors**: edit `res/values/colors.xml` (gradient colors, button colors, accent color).
- **Change app name/icon**: edit `strings.xml` (`app_name`) and the drawables in `res/drawable/ic_launcher_*.xml`.

## Notes
- Written entirely in **Java** (not Kotlin) and **XML** layouts, per your requirements — no external quote API needed, so it works fully offline.
- Uses AndroidX, Material Components, ConstraintLayout, and CardView (all standard, auto-downloaded via Gradle).
