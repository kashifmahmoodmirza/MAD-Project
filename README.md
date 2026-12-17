# MAD-Project

Android Application Development coursework project by **Kashif Mahmood Mirza**. Built with Java and XML in Android Studio. The same application contains the common screens from Assignment 2 and the adapters, data sources, menus, tabs, and drawer required for Assignment 3.

**GitHub repository:** https://github.com/kashifmahmoodmirza/MAD-Project

## Features

### Assignment 2 — Common screens
- Splash screen showing the app identity, then navigation to Login.
- Login with email/password validation, plus Register and Forgot Password navigation.
- Register with name, email, password, and confirmation validation.
- Simulated password recovery and reset flow.
- Dashboard, profile information, and logout.
- Explicit intents connect the Activities. Authentication is intentionally local/demo-only; no backend is configured.

### Assignment 3 — Data, adapters, and navigation
- **Notes:** SQLite local database, CRUD actions, important flag, sorting, and custom `RecyclerView` adapter.
- **Courses:** internal `strings.xml` array displayed with `ListView` and Android's `ArrayAdapter`.
- **Resources:** bundled `assets/resources.json` parsed with `org.json`, displayed with `GridView` and a custom `BaseAdapter`.
- **Menus:** toolbar options menu, note/course context menus, and per-note popup menu.
- **Navigation:** `TabLayout` + `ViewPager2` for Notes/Courses/Resources; `DrawerLayout` + `NavigationView` for sections and app modules.
- Default and night-mode colors, XML layouts, and string resources.

## Navigation flow

`Splash → Login → Dashboard`

- Login → Register → Login
- Login → Forgot Password → Reset Password → Login
- Dashboard tabs and drawer → Notes / Courses / Resources
- Drawer → Profile / About / Logout
- Toolbar options → Add, sort, refresh, clear notes, About, Logout

Long-press a note to edit or delete it. Use its ⋮ popup for important/share/details actions. Long-press a course to view details or create a note for it.

## Data and demo login

- Notes are stored locally in SQLite and include sample notes on first database creation.
- Course titles are stored in the `courses` string array.
- Resource cards are bundled in `app/src/main/assets/resources.json`.
- Demo credentials: **kashif@test.com** / **123456**.

These credentials and all authentication flows are for demonstration only. Do not use this app to protect real accounts or personal data.

## Build and run

1. Open the repository root in Android Studio.
2. Install an Android SDK compatible with the project's `compileSdk` and allow Gradle sync to finish.
3. Run the `app` configuration on an emulator or Android device.

The project uses the Gradle wrapper (`gradlew` / `gradlew.bat`). Do not commit machine-specific `local.properties` or generated build output.

## Assignment 1 document

See [FEASIBILITY-STUDY.md](FEASIBILITY-STUDY.md) for the individual feasibility study, functional requirements, resources, limitations, and open-source alternatives.

## Submission screenshot checklist

Capture these yourself in Android Studio/emulator before submission (screenshots are not fabricated or included):

- Android Studio with the base project open, full screen including the taskbar (Assignment 1).
- Relevant app source showing the adapter and local data source implementation.
- App output screens demonstrating login/dashboard, notes/data, menus, tabs, and navigation drawer.
- The published GitHub repository page.

Add the required screenshots to the submission document and include the repository URL above. No screenshots were available in the workspace to add here.
