# SafeSpot

# **SafeSpot Gdańsk — MVP Product Requirements**

**Version:** 0.1 — Course MVP

**Reporting area:** Gdańsk, all 35 administrative districts (city boundary). Source: [Podział administracyjny Gdańska](https://www.gdansk.pl/urzad-miejski/podzial-administracyjny-gdanska,a,647), stan na 31 grudnia 2023.

**Platform:** Native Android application

**Technology Constraint:** Kotlin

**Map:** MapLibre Compose with OpenFreeMap Liberty tiles (`https://tiles.openfreemap.org/styles/liberty`). No map API key.

**MVP Use Case:** Wild boar sighting reports

# **1. Product Goal**

Enable residents to report and view recent wild boar sightings on a map within the administrative boundary of Gdańsk.

The product provides community-reported observations, not real-time animal tracking or verified safety guarantees.

# **2. Target Users**

- Residents of Gdańsk.
- People walking dogs or spending time outdoors.
- Other pedestrians in the city.

No user registration is required for the initial MVP.

# **3. Functional Requirements**

**FR-01 — Map Display**

**Priority:** Must Have

The application shall display an OpenFreeMap map focused on Gdańsk. The city boundary is the supported reporting area.

**Acceptance criteria:**

- On the first launch the map loads after the user leaves the start screen. Later launches open the map directly.
- Users can zoom and pan.
- The supported reporting area is visually identifiable.
- Map loading failures display an understandable message.
- When the user grants location permission, the camera opens on the device location. The **Moja lokalizacja** control returns the camera there.
- Without that permission the camera shows Gdańsk. A report is stored at the device location, so adding one needs that permission.

**FR-02 — Display Sighting Reports**

**Priority:** Must Have

The application shall display active sighting reports of the categories selected in Moje typy zgłoszeń as map markers.

**Acceptance criteria:**

- Each active report whose category is selected in Moje typy zgłoszeń is represented by a marker. Wild boar is selected when the application starts and uses an orange pin.
- A category that is not selected stays stored and is absent from the map.
- Each report also draws a 50 m area around its point. Areas of the same category merge into one region, and the crossing keeps the same fill as the rest of that region.
- Selecting a marker displays its details.
- Expired reports are not displayed as active.
- An empty map is handled correctly without implying the area is safe.

**FR-03 — Report Details**

**Priority:** Must Have

Users shall be able to inspect an individual report.

**Acceptance criteria:**

- The report displays its category, location, submission time and optional description.
- The application identifies reports as unverified community observations.
- The submission time is the only time shown. The user does not enter a separate observation time.

**FR-04 — Submit Sighting**

**Priority:** Must Have

Users shall be able to report a wild boar sighting.

**Required information:**

- Report category, chosen before the report is added: Wild Boar.
- Location equal to the device location shown on the map at the moment of adding. The user cannot move that point.

**Acceptance criteria:**

- The user opens Dodaj from the center of the bottom bar, selects a category and then adds the report. There is no text comment.
- The map shows the device location that will be stored. Panning the map does not change the stored point.
- The application sets `observedAt` and `reportedAt` to the submission instant.
- Only locations inside the administrative boundary of Gdańsk are accepted.
- Required fields are validated.
- Successful submissions are stored and appear on the map.
- Submission failures are clearly communicated.

**FR-05 — Report Expiration**

**Priority:** Must Have

The active map shows a report while its `expiresAt` is still in the future.

`expiresAt` is `observedAt` plus the workspace expiration duration. The duration is stored on the report at submission. The duration itself is a field of the workspace document, not a constant in the application. A later change of that field applies to new submissions and leaves existing `expiresAt` values unchanged.

**Acceptance criteria:**

- Expiration is calculated from the submission instant and the current workspace duration.
- Expired reports do not appear as active sightings.
- The user cannot submit a past or future observation time.
- The expiration duration can be changed by editing the workspace document, without redesigning the report data structure.

**FR-06 — Basic Data Refresh**

**Priority:** Must Have

Users shall be able to retrieve recently submitted reports without restarting the application.

**Acceptance criteria:**

- A refresh operation retrieves current active reports. The action sits in Ustawienia, the last item of the bottom bar.
- New reports can become visible after refresh.
- Network errors do not crash the application.

**FR-07 — Report Category**

**Priority:** Must Have

Every report shall have a category identifier. The category in this version is `WILD_BOAR`.

**Acceptance criteria:**

- The user chooses Dzik before adding a report.
- A wild boar report uses an orange pin and area.
- Next to the category, the screen says that further hazard categories are coming soon and that an idea can be sent to safe.spot.poland@gmail.com. The same note is in Moje typy zgłoszeń.
- The stored `description` is an empty string. The user does not enter a comment.

**FR-08 — Abuse protection**

**Priority:** Must Have

Anonymous clients can read sightings and create a valid one. They cannot update or delete sightings, and they cannot write the workspace document.

Firestore security rules accept a new sighting only when it matches `SightingReport`, `workspaceId` is the **Dziki w Gdańsku** workspace, `category` is `WILD_BOAR`, and the document has no name, email or phone.

One installation may create at most **5** sightings in **60** minutes. The installation id is generated on the device and used only for this limit. It is not shown on the map or in report details, and it is not a user account. Firebase App Check is enforced on Cloud Firestore, so a client that is not the app cannot submit. Security rules do not read `request.app`: that field is not part of the Firestore rules language, and a reference to it denies every write.

**Acceptance criteria:**

- A valid sighting from the app is stored.
- A malformed sighting is rejected.
- The sixth sighting from the same installation inside 60 minutes is rejected.
- The rejection is shown as a clear message.
- A client cannot update or delete an existing sighting.

**FR-09 — Bottom bar**

**Priority:** Must Have

The application has a bottom bar. From left to right the places are: Profil, Moje typy zgłoszeń, Dodaj, Info, Ustawienia.

**Acceptance criteria:**

- Profil states that the application has no account and that a report stores no name, email or phone. It names the workspace Dziki w Gdańsku. It also holds the watch switch from FR-11.
- Moje typy zgłoszeń is the place immediately left of Dodaj. It chooses which categories the map shows.
- Dodaj is a circle with a plus in the center of the bar. It opens the form from FR-04.
- Info is the place immediately right of Dodaj. It opens the start screen again so the user can reread the rules. It does not change whether the start screen appears at launch.
- Ustawienia is the last place on the bar and holds the refresh from FR-06.

**FR-10 — Start screen**

**Priority:** Must Have

The start screen appears only the first time the application is opened. Later launches open the map. Info on the bottom bar shows the same screen again.

**Acceptance criteria:**

- The screen shows an orange boar face in the same color as the wild boar pins: two ears, two eyes, a snout and tusks.
- Under the name, the screen shows “Zgłoś obecność dzików w Gdańsku”.
- The text says the application exists so people warn each other about wild boar. It asks for reasonable use and real sightings only. A marker can be placed only at the device location, it draws a 50 m area, and it disappears after 2 hours.
- The screen states that the reports are unverified and that an empty map does not mean the area is safe.
- The first time, the user opens the map from this screen. That choice is remembered. A later visit from Info returns to the map and leaves the remembered choice in place.

**FR-11 — Watch notifications**

**Priority:** Must Have

Profil contains a switch for push notifications. When it is on, the sheet shows a map and a radius slider from 200 m to 5 km. The circle is centered on the device location inside Gdańsk. A button moves that center to the current device location.

A new wild boar sighting whose point lies inside that circle produces a push notification on the device. The installation that submitted the sighting does not receive that notification. The watch is stored in Firestore collection `watches`, one document per installation: `enabled`, FCM `token`, `latitude`, `longitude`, `radiusMeters`, `updatedAt`. Clients cannot read these documents. A Cloud Function in `europe-central2` reads them with the Admin SDK when a sighting is created and sends the message.

**Acceptance criteria:**

- The switch starts off. Turning it on asks for notification permission on Android 13+ and for location if it is missing.
- The map draws the chosen circle. The slider changes only the radius.
- The center stays where it was set until the user moves it to the current location.
- With the switch off, a new sighting does not send a push to that installation.
- With the switch on, a sighting inside the circle sends a push. A sighting outside the circle does not.
- The push arrives while the application is closed.

# **4. Non-Functional Requirements**

| **ID** | **Requirement** |
| --- | --- |
| NFR-01 | Android application implemented in Kotlin |
| NFR-02 | Simple, understandable interface |
| NFR-03 | Basic input validation |
| NFR-04 | Graceful handling of network failures |
| NFR-05 | No mandatory user account |
| NFR-06 | The map centers on the device location when the user grants it. Submitting a sighting requires location permission and a current device location |
| NFR-07 | Sighting reports stored in Cloud Firestore, one document per report; every session can read sightings and create a valid one |
| NFR-08 | Firestore security rules, Firebase App Check, and a limit of 5 sightings per installation per 60 minutes |

# **5. Minimal Data Model**

**Workspace**

| **Field** | **Type** | **Required** |
| --- | --- | --- |
| id | String | Yes |
| name | String | Yes |
| expirationMinutes | Integer | Yes |

The first workspace is named **Dziki w Gdańsku** and its `expirationMinutes` is **120**. The application reads this workspace and uses its `expirationMinutes` when a sighting is submitted. The MVP has no screen for creating or editing workspaces.

**SightingReport**

| **Field** | **Type** | **Required** |
| --- | --- | --- |
| id | String | Yes |
| workspaceId | String | Yes |
| category | String | Yes |
| latitude | Double | Yes |
| longitude | Double | Yes |
| observedAt | Timestamp | Yes |
| reportedAt | Timestamp | Yes |
| expiresAt | Timestamp | Yes |
| description | String | No |

The report model shall not require personal information such as name, email address or phone number.

`observedAt` and `reportedAt` are both the submission instant. `expiresAt` is that instant plus the workspace `expirationMinutes`.

A sighting is inside the reporting area when its point lies within the administrative boundary of Gdańsk. That boundary is the union of these districts:

Aniołki, Brętowo, Brzeźno, Chełm, Jasień, Kokoszki, Krakowiec-Górki Zachodnie, Letnica, Matarnia, Młyniska, Nowy Port, Oliwa, Olszynka, Orunia Górna-Gdańsk Południe, Orunia-Św. Wojciech-Lipce, Osowa, Piecki-Migowo, Przeróbka, Przymorze Małe, Przymorze Wielkie, Rudniki, Siedlce, Stogi, Strzyża, Suchanino, Śródmieście, Ujeścisko-Łostowice, VII Dwór, Wrzeszcz Dolny, Wrzeszcz Górny, Wyspa Sobieszewska, Wzgórze Mickiewicza, Zaspa Młyniec, Zaspa Rozstaje, Żabianka-Wejhera-Jelitkowo-Tysiąclecia.

**Persistence:** Cloud Firestore. Collection `workspaces` holds workspace documents; the first document is **Dziki w Gdańsku**. Collection `sightings` holds reports. Document id equals `id`. `workspaceId` points at the workspace. `observedAt`, `reportedAt` and `expiresAt` are timestamps. An active sighting belongs to **Dziki w Gdańsku** and its `expiresAt` is still in the future. The classroom build reads and writes these live collections. No user account is required to submit or read a report.

# **6. Explicitly Out of Scope**

The initial MVP will not implement:

- User accounts and social profiles.
- Photo or video uploads.
- Automatic route recommendations.
- Wildlife identification using AI.
- Real-time movement tracking.
- Integration with city administration systems.
- A text comment on a report.
- Public analytics dashboards.
- Administrative moderation interfaces.
- A screen for creating or editing workspaces.
- A user-selected observation time.
- iOS support.

# **7. Success Criteria**

The MVP is functionally complete when:

1. The application launches on an Android device or emulator.
2. Users can navigate the Gdańsk map.
3. Users can submit a valid wild boar sighting.
4. The report is persisted and visible to another application session.
5. Users can view the report details.
6. Expired reports are excluded from active sightings.
7. Invalid input and unavailable network connections are handled without crashing.
8. A sixth sighting from the same installation within 60 minutes is rejected without crashing.

# **8. Product Risks and Assumptions**

| **Risk** | **Initial Mitigation** |
| --- | --- |
| False or malicious reports | 5 sightings per installation per 60 minutes, App Check, and create-only security rules |
| Outdated sightings | Time-limited visibility |
| Misleading sense of safety | Explicit unverified-report disclaimer |
| Limited initial adoption | One reporting category (wild boar) and time-limited visibility |
| Map service configuration or cost | MapLibre Compose and public OpenFreeMap tiles; the app does not use a map API key |
| Insufficient development time | Fixed MVP scope with stretch goals separated |

# **9. Future Roadmap**

**Phase 2 — Community Reporting**

- Additional categories (damaged infrastructure, hazards).
- Photo attachments.
- Report confirmation and moderation.
- Report filtering.

**Phase 3 — Local Awareness**

- Optional user accounts.
- Aggregated reporting and trend analysis.
- Potential integrations with municipal services.

# **10. Open Product Decisions**

None. The decisions for this draft are recorded above.