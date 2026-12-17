# Individual Feasibility Study — MAD Project

**Project idea:** Student Learning Hub — an Android app for students to manage study notes and access course/resource links.  
**Prepared by:** Kashif Mahmood Mirza  
**Platform:** Android (Java + XML)

## 1. Purpose and Feasibility

The app provides a small, offline-friendly place for students to organize learning materials. The scope is suitable for an individual course project: it uses Android Studio, local storage, and bundled sample data, so it can be developed and demonstrated without paid services or a backend. The main trade-off is that local demo authentication and data are not suitable for real accounts or cross-device use.

## 2. Functional Requirements

| Area | Features / expected behavior |
|---|---|
| Entry and accounts | Splash screen; login; register with name/email/password confirmation; input validation; simulated forgot/reset password flow. |
| Dashboard | Consistent app bar, cards/modules, profile access, and logout. |
| Study notes | List, add, view, edit, delete, mark important, sort, refresh, and clear notes. |
| Learning content | Browse course list and learning-resource grid; open resource links. |
| Navigation | Explicit Activity intents for account/profile flows; tabs and navigation drawer for dashboard sections. |
| Interaction | Options menu for app actions, long-press context menus for item actions, and popup menus on notes. |
| Appearance | Shared colors and layouts, string resources, and night-mode colors/theme resources. |

## 3. Resources and Technology Stack

| Resource | Use |
|---|---|
| Android Studio, Android SDK, Gradle | IDE, emulator/build tools, and project automation. |
| Java 11 + Android XML | App logic and screen layouts; Android framework Activities and Fragments. |
| AndroidX AppCompat, Activity, ConstraintLayout, ViewPager2, RecyclerView, DrawerLayout | Compatibility, layouts, lists, and navigation. |
| Material Components | Toolbar, tabs, navigation drawer, dialogs, and floating action button. |
| SQLite (`SQLiteOpenHelper`) | On-device notes storage and CRUD operations; no network needed. |
| `strings.xml` array + `assets/resources.json` | Bundled course and resource data. JSON is parsed with Android's `org.json`. |
| Android emulator/device | Functional and screen-size testing; no paid API key is required. |

## 4. Risks and Limitations

| Risk / limitation | Impact | Mitigation or boundary |
|---|---|---|
| Hardcoded demo login and simulated recovery | No real identity verification; credentials can be discovered. | Clearly label as coursework only; never use for real accounts. |
| SQLite and bundled JSON are device-local | No backup/sync across devices; content becomes stale. | Provide sample data and document the local-only scope; add a backend only in a future phase. |
| External resource URLs can change or require internet | Links may fail during a demonstration. | Handle link-launch errors and keep core notes usable offline. |
| Device/API and screen-size differences | UI or behavior may vary across Android versions. | Test on emulator configurations and use AndroidX/Material compatibility components. |
| Limited individual-project time | Feature growth may delay testing and documentation. | Prioritize required flows and use local data instead of paid services. |

## 5. Open-Source Alternatives

| Current choice | Alternative open-source option | Trade-off |
|---|---|---|
| Java + XML | Kotlin + Jetpack Compose | Modern declarative UI, but would change the required Java/XML coursework stack. |
| `SQLiteOpenHelper` | AndroidX Room | Compile-time query checks and less boilerplate; requires dependency/setup changes. |
| Bundled JSON / local-only data | Self-hosted Supabase (PostgreSQL) or a self-hosted REST service | Enables shared data; requires hosting, network handling, and security configuration. |
| AndroidX/Material UI | Android platform widgets and AndroidX components | Fewer design dependencies, but more UI styling work. |

## 6. Conclusion

The Student Learning Hub is technically and economically feasible as a course prototype. Its selected stack is free to develop and supports the required screens, adapters, local data integration, menus, tabs, and drawer. The main constraints—demo-only authentication and data stored locally—are explicit and can be addressed later with secure authentication and a hosted data service.
