# A207542_LIMINGSONG_NORIZAL_Project1 — FitTrack (SDG 3)

**Project 1: Complete SDG Mobile Application**
A five-screen Jetpack Compose app that records daily activity and turns it into
steps, distance, calories and active minutes, with two weekly goals.

> No Room, no Firebase — all state lives in **one ViewModel**, as required by the
> Project 1 brief. (Room is only used in Lab 5.)

---

## 1. Problem statement (short version)

Many Malaysian adults do not reach the WHO recommendation of **150 active
minutes per week**, and non-communicable diseases (diabetes, hypertension,
heart disease) remain leading causes of death (SDG 3.4). People know they
should move more, but they cannot see their weekly pattern, so they rarely
notice when they fall below target.

**Solution:** FitTrack logs an activity in a few seconds, converts it into
steps, distance, calories and active minutes, and shows progress towards
**70,000 steps** and **150 active minutes** per week, plus a history list.

Full statement: `Project1_Problem_Statement.docx`.

---

## 2. Five screens (Navigation Compose)

| # | Screen | Route | Role |
|---|--------|-------|------|
| 1 | Home | `home` (start) | SDG 3 message, weekly totals, goal bar, recent activities |
| 2 | Add Activity | `add` | Form: type, steps, active minutes, date, note + validation |
| 3 | Progress Report | `impact` | Calculation: totals, both goals, breakdown by activity type |
| 4 | Activity Details | `entry/{entryId}` | Item detail via route argument, delete action |
| 5 | Activity History | `entries` | Summary list, newest first |

Route strings are constants in `navigation/Routes.kt`; the graph is declared in
`MainActivity.kt`.

## 3. ViewModel + shared state (one ViewModel)

```
AddEntryScreen ──addEntry()──▶ HealthViewModel.entries (mutableStateOf)
                                   │
        ┌──────────────────────────┼──────────────────────────┐
        ▼                          ▼                          ▼
   HomeScreen                ImpactScreen                History / Detail
 (weekly totals)          (goals, breakdown)            (list, per-item stats)
```

- `ActivityEntry` data class: id, type, steps, minutes, calories, date, note.
- `HealthViewModel` owns `entries` and computes `totalSteps`, `totalMinutes`,
  `totalCalories`, `totalDistanceKm`, `stepGoalProgress`,
  `minutesGoalProgress`, `typeTotals`.
- Calories = steps × 0.04 + minutes × 3; distance = steps × 0.7 m.

## 4. Demo flow (for the live 3-minute presentation)

1. **Home** — show the SDG 3.4 card, empty state and 0 totals.
2. **Add Activity** — choose *Walking*, `5000` steps, `40` minutes, keep
   today's date, tap **Save Activity**.
3. **Activity History** — the new record is already at the top.
4. **Tap it** → **Activity Details** shows `entryId` and the item's stats
   (3.50 km, 320 kcal).
5. **Back to Home** — totals and recent list update.
6. **Progress Report** — weekly goals (steps and minutes) and the breakdown.
7. Add a second activity (*Running*, 6000 steps, 35 min) to show the totals
   change.

## 5. Likely Q&A

**Q: Where is your data stored?** In one `HealthViewModel` as
`mutableStateOf<List<ActivityEntry>>`. No database — the brief forbids
Room/cloud.

**Q: What happens on rotation?** The ViewModel survives, so entries stay.
(Form drafts are local `remember` state.)

**Q: How do screens share data?** The ViewModel is created once above the
`NavHost`; every screen receives the same instance.

**Q: How does screen 4 know which activity to show?** Route
`entry/{entryId}` → `arguments.getLong("entryId")` → lookup in the ViewModel.

**Q: What is the SDG link?** SDG 3, target 3.4 — reduce premature deaths from
non-communicable diseases by one third by 2030.

**Q: How are calories calculated?** `steps × 0.04 + minutes × 3`; distance is
`steps × 0.7 m`; goals are 70,000 steps and 150 active minutes per week.

## 6. Build & test

```
gradlew.bat assembleDebug
gradlew.bat testDebugUnitTest
```

`HealthViewModelTest` covers adding entries, calorie calculation, totals,
goal clamping, deletion and the type breakdown.

## 7. Submission checklist (UKMFolio)

- [x] Project ZIP named `A207542_LIMINGSONG_NORIZAL_Project1`
- [ ] 3-minute live presentation (SDG + problem + demo + Lab 1–4)
- [x] Problem statement DOCX
- [x] Project name visible on Home
- [ ] Upload to UKMFolio

## 8. Screenshots (screenshots/ folder)

| File | Screen |
|------|--------|
| `01_home_empty.png` | Home before any activity |
| `02_add_form.png` | Add Activity, filled in |
| `03_entries_list.png` | Activity History with two records |
| `04_entry_detail.png` | Activity Details with route argument |
| `05_impact_report.png` | Progress Report |
| `06_home_with_data.png` | Home after adding activities |
