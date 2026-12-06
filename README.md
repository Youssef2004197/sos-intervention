<div align="center">

# UNIVERSITY OF TUNIS EL MANAR

### FACULTY OF ECONOMIC SCIENCES AND MANAGEMENT OF TUNIS

**Academic Year: 2026–2027**
**Module: Mobile Development**

## SOS Intervention
*A native Android directory of domestic emergency professionals*

</div>

### Prepared by

| Student | Full Name | Academic Level | Group |
|---|---|---|---|
| Student 1 | Youssef Rezgui | 3rd Year Business Computing (BI) | A01 |
| Student 2 | Taha Hasnaoui | 3rd Year Business Computing (BI) | A04 |

### Supervised by

**Professor: Mr. Mohamed Nidhal Jelassi**

---

## Table of Contents

1. [Project Presentation](#project-presentation)
2. [Features](#features)
3. [Technologies Used](#technologies-used)
4. [Project Structure](#project-structure)
5. [Application Workflow](#application-workflow)
6. [UI/UX Presentation](#uiux-presentation)
7. [Installation and Execution](#installation-and-execution)
8. [GitHub Collaboration](#github-collaboration)
9. [Authors](#authors)
10. [Academic Supervision](#academic-supervision)

---

## Project Presentation

**SOS Intervention** is a native Android application that helps users quickly find professionals specialized in domestic emergencies, such as:

- Plumbers
- Locksmiths
- Electricians
- Telecom technicians
- Coffee machine repair specialists
- Other domestic intervention professionals (air-conditioning technicians, appliance repairers, carpenters)

**Objective.** When something breaks at home, the user opens the app, browses a directory of professionals, sees at a glance who is available and at what hourly rate, and contacts the chosen professional in two taps: by phone, on a map, or by requesting a quotation by email.

**How users interact with it.** The main screen shows the list of professionals. A checkbox filters the list to show only available professionals. Selecting a professional opens a detail sheet with the complete profile and three quick actions: call, locate, and request a quotation.

---

## Features

| Feature | Description |
|---|---|
| Professionals directory | A list of 12 professionals loaded in memory at launch (available and unavailable) |
| Custom ListView | `ListView` with a custom row layout (`item_expert.xml`) |
| Custom ArrayAdapter | `ExpertAdapter` extends `ArrayAdapter<Expert>` |
| Availability indicator | Green dot when available, red dot when unavailable |
| Availability filter | "Afficher uniquement les disponibles" checkbox updates the **existing** adapter (no new instance) |
| Conditional row styling | Unavailable **and** hourly rate strictly above 50 DT: light gray row, red strikethrough price |
| Expert detail sheet | Full profile: name, specialty, hourly rate, phone, email, GPS coordinates, availability |
| Rank in displayed list | Shows, for example, "Intervenant n°4 sur 12", based on the currently displayed (filtered) list |
| Call | Opens the phone dialer with the number pre-filled (`ACTION_DIAL`) |
| Locate | Opens a map application on the expert's GPS coordinates (`geo:` URI) |
| Request a quotation | Opens an email application with recipient, subject, and pre-filled message signed with both students' names (`ACTION_SENDTO`) |
| Intent safety | Every implicit intent is checked with `resolveActivity()`; a `Toast` is displayed if no compatible app exists |
| Intent keys | All `putExtra` keys are prefixed with `YR_` and centralized in `IntentKeys` |

---

## Technologies Used

| Technology | Usage |
|---|---|
| Java | Application logic |
| Android Studio | Development environment |
| XML | Layouts, drawables, styles, and resources |
| Android SDK | `ListView`, `ArrayAdapter`, explicit and implicit `Intent` |
| Material Components | `MaterialButton` and the application theme |
| Git | Version control |
| GitHub | Remote repository, branches, and Pull Requests |

---

## Project Structure

```
sos-intervention/
├── README.md
└── app/
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/sosintervention/
        │   ├── Expert.java
        │   ├── ExpertAdapter.java
        │   ├── IntentKeys.java
        │   ├── MainActivity.java
        │   └── DetailActivity.java
        └── res/
            ├── drawable/
            │   ├── bg_card.xml
            │   ├── bg_icon_circle.xml
            │   ├── bg_rank_badge.xml
            │   ├── bg_status_available.xml
            │   ├── bg_status_unavailable.xml
            │   ├── ic_plumber.xml
            │   ├── ic_locksmith.xml
            │   ├── ic_electrician.xml
            │   ├── ic_telecom.xml
            │   ├── ic_coffee.xml
            │   ├── ic_climatisation.xml
            │   ├── ic_carpenter.xml
            │   ├── ic_appliance.xml
            │   ├── ic_call.xml
            │   ├── ic_location.xml
            │   └── ic_mail.xml
            ├── layout/
            │   ├── activity_main.xml
            │   ├── activity_detail.xml
            │   └── item_expert.xml
            └── values/
                ├── colors.xml
                ├── dimens.xml
                ├── strings.xml
                ├── styles.xml
                └── themes.xml
```

### Java classes

| Class | Role |
|---|---|
| `Expert` | Data model: name, specialty, hourly rate, phone, email, latitude, longitude, availability, icon resource id |
| `ExpertAdapter` | Custom `ArrayAdapter<Expert>`; builds each row and applies the conditional styling in `getView()` |
| `IntentKeys` | Constants for all `putExtra` keys (prefixed `YR_`) |
| `MainActivity` | Directory screen: creates the 12 experts, sets up the list, applies the filter, opens the detail screen |
| `DetailActivity` | Detail screen: validates received data, displays the profile and rank, runs the three implicit intents |

### XML resources

| File | Role |
|---|---|
| `activity_main.xml` | Header, availability checkbox, `ListView`, empty-state message |
| `item_expert.xml` | One row of the list |
| `activity_detail.xml` | Profile card, information card, three action buttons inside a `ScrollView` |
| `colors.xml`, `dimens.xml`, `strings.xml` | Reusable colors, dimensions, and texts (no hardcoded values in layouts) |
| `styles.xml`, `themes.xml` | Shared text and button styles; application theme |
| `drawable/` | Row/status/badge shapes and vector icons for each specialty and action |

---

## Application Workflow

1. **Launch the application.** The directory of 12 professionals is displayed.
2. **Browse the professionals.** Each row shows the specialty icon, name, specialty, hourly rate, and availability dot.
3. **Activate the availability filter.** Checking the box shows only available professionals; unchecking restores the full list.
4. **Select a professional.** Tapping a row opens the detail sheet.
5. **View the details.** The full profile and the rank in the displayed list are shown.
6. **Call the professional.** The dialer opens with the number pre-filled.
7. **Locate the professional.** A map application opens on the GPS coordinates.
8. **Request a quotation.** An email application opens with a pre-filled message signed by both students.

---

## UI/UX Presentation

- **Layouts:** vertical `LinearLayout` for screens and rows; `ScrollView` on the detail screen so it works on small screens and in landscape; `FrameLayout` to overlay the empty-state message on the list.
- **Colors:** deep blue as primary color, orange as accent (emergency feel), green and red for availability, light gray for unavailable high-rate rows.
- **Icons:** vector drawables (one per specialty and one per action), scalable on every screen density.
- **Typography:** bold names, secondary-colored specialties, consistent sizes defined in `dimens.xml`.
- **Accessibility:** content descriptions on icons and status dots, 48dp minimum touch height for the checkbox, high-contrast text.
- **Consistency:** both screens share the same header, background, cards, and spacing.

---

## Installation and Execution

1. **Clone the repository**
   ```bash
   git clone https://github.com/<owner>/sos-intervention.git
   ```
2. **Open in Android Studio:** *File > Open* and select the cloned `sos-intervention` folder.
3. **Synchronize Gradle:** wait for the automatic sync, or click *File > Sync Project with Gradle Files*.
4. **Run the application:**
   - On an emulator: create a device in *Device Manager* (an image with Google APIs or Google Play is recommended so the map action can be tested), then click *Run*.
   - On a physical device: enable *Developer options* and *USB debugging*, connect the phone, select it, then click *Run*.

**Requirements:** Android Studio (recent version), minimum SDK 24 (Android 7.0).

---

## GitHub Collaboration

Both students work in the **same** repository, each on a dedicated branch.

| Branch | Purpose |
|---|---|
| `main` | Integrated and tested project |
| `dev-student1` | Youssef Rezgui: model, resources, `MainActivity`, `ExpertAdapter`, list layouts |
| `dev-student2` | Taha Hasnaoui: `DetailActivity`, detail layout, implicit intents |

**Workflow**

1. Youssef creates the repository and pushes the base project and shared resources to `main`.
2. Taha clones the repository; each student creates and pushes their own branch.
3. Each student commits small, logical tasks (commit messages in English) and pushes to their own branch.
4. Completed work is integrated into `main` through **Pull Requests** on GitHub, then merged.
5. Before integrating, each student synchronizes their branch with the latest `main` and resolves any conflict.
6. The final application is built and tested from `main`.

---

## Authors

| Name | Level | Group |
|---|---|---|
| Youssef Rezgui | 3rd Year BI | A01 |
| Taha Hasnaoui | 3rd Year BI | A04 |

---

## Academic Supervision

**Mr. Mohamed Nidhal Jelassi**
Mobile Development Module
Faculty of Economic Sciences and Management of Tunis
University of Tunis El Manar
Academic Year 2026–2027
