# Project 1 — 3-minute presentation (FitTrack, SDG 3)

**Project:** `A207542_LIMINGSONG_NORIZAL_Project1`
**Format:** 3 minutes speaking + demo, then 1 question from Lab 1–Lab 4.

---

## Before you start (5-minute checklist)

1. Emulator running, app installed, Home visible (empty is fine — you add one live).
2. Android Studio tabs open, font size 18–22:
   - `MainActivity.kt`
   - `ui/screens/HomeScreen.kt`
   - `ui/screens/AddEntryScreen.kt`
   - `ui/HealthViewModel.kt`
   - `ui/theme/Theme.kt`
3. Close the Lab 4 / Lab 5 windows.
4. Practice once: Home → Add → Save → History → Detail → Home → Progress.

---

## Script (≈ 3:00)

### 0:00–0:20 — Who / what / SDG

> "Good morning. I'm Li Ming Song, matric A207542. My Project 1 is **FitTrack**,
> built around **SDG 3 — Good Health and Well-being**, target 3.4: reducing
> premature deaths from non-communicable diseases by 2030."

*(Point to the project name at the top of the Home screen.)*

### 0:20–0:50 — Problem and solution

> "Many Malaysian adults do not reach the WHO recommendation of 150 active
> minutes a week, and diseases like diabetes and hypertension are still leading
> causes of death. The problem is that people cannot see their weekly pattern,
> so they do not notice when they are below target.
>
> FitTrack makes activity visible: the user logs steps and active minutes, and
> the app converts them into distance, calories and goal progress."

### 0:50–1:50 — App demo (5 screens)

> "This is **Screen 1, Home** — the SDG message, my weekly totals and the step
> goal. I press **Add Activity**, which calls `navigate("add")`.
>
> **Screen 2** is the form: I choose *Walking*, type `5000` steps and `40`
> active minutes, keep today's date, then press **Save Activity**.
>
> The app opens **Screen 5, Activity History** — the record is already there
> because both screens share the same ViewModel. I tap it for **Screen 4,
> Activity Details**, opened with the route argument `entryId`; it shows 3.50 km
> and 320 kcal for this item.
>
> Back on Home, the totals changed. Finally, **Screen 3, Progress Report**,
> shows both weekly goals and the breakdown by activity type."

### 1:50–2:45 — How Lab 1 to Lab 4 are applied

> "**Lab 1 — UI components.** The app uses `Column`, `Row`, `Box`, `Text`,
> `Image` and `Modifier`. Home is a `Column` at line 59, the two buttons are in
> a `Row` at line 160, and the SDG badge is an `Image` at line 94.
>
> **Lab 2 — state.** On the Add screen I use `remember { mutableStateOf(...) }`
> — the variables are `type`, `steps`, `minutes`, `date`, `note` and
> `showErrors` at lines 56 to 63.
>
> **Lab 3 — Material Design.** The theme is called in `MainActivity.kt` line 37
> and defined in `Theme.kt` line 77; the primary colour is `#006B5C` in
> `Color.kt`, plus `Typography` and `Shapes`. Cards are used throughout, and
> the expandable card uses `animateContentSize()`.
>
> **Lab 4 — navigation and ViewModel.** The `NavHost` is at line 54 with five
> destinations. The detail route is `entry/{entryId}` — declared with
> `navArgument` at line 77 and read with `getLong` at line 80. One
> `HealthViewModel` is created above the NavHost, so all screens share state."

### 2:45–3:00 — Close

> "So FitTrack takes a Lab 1 layout, adds Lab 2 interaction, a Lab 3 theme, and
> Lab 4 navigation with one ViewModel. Thank you — I'm ready for your question."

*(Optional: "I used AI to help structure the project, but I can explain and
modify every screen live.")*

---

## Likely question (one from Lab 1–Lab 4) + answers

### Lab 1 — layout

**Q: Why a Column here and a Row there?**
A: "Column stacks vertically — the whole Home screen is a Column at line 59.
Row places children side by side — the two buttons (line 160) and each
`StatRow` label/value pair use a Row."

**Q: Where is Box used?**
A: "In `AddEntryScreen`, the activity dropdown is wrapped in a `Box` so the
`DropdownMenu` can be anchored to the button."

**Q: What does `Modifier.fillMaxWidth().padding(16.dp)` do?**
A: "`fillMaxWidth` makes the card use the full width; `padding` adds space
inside or around it; `Arrangement.spacedBy(12.dp)` adds equal gaps."

### Lab 2 — state

**Q: What is a state variable here? Show me.**
A: "`var steps by remember { mutableStateOf("") }` at line 57 of
`AddEntryScreen`. Typing updates `steps`, Compose sees the change and
re-renders the text field."

**Q: Difference between `remember` and `rememberSaveable`?**
A: "`remember` survives recomposition, `rememberSaveable` also survives
rotation. My saved activities live in the ViewModel, so only draft text is
affected; I could switch to `rememberSaveable` if needed."

**Q: Why does the list update on another screen?**
A: "The ViewModel stores `entries` in `mutableStateOf` (line 26). Both screens
read it, so adding an activity triggers recomposition everywhere."

### Lab 3 — theme

**Q: Where is your theme defined and applied?**
A: "Defined in `ui/theme/Theme.kt` line 77, applied in `MainActivity.kt` line 37.
Colours are in `Color.kt` (`primaryLight = #006B5C`), typography in `Type.kt`,
shapes in `Shape.kt`."

**Q: How would you change the main colour right now?**
A: "Change `primaryLight` and `primaryDark` in `Color.kt`, rebuild — every screen
follows because they use `MaterialTheme.colorScheme`."

**Q: Where is the animation?**
A: "`ExpandableInfoCard` uses `animateContentSize()`; I use it on the Progress
screen for the 'How we calculate' card."

### Lab 4 — navigation / ViewModel

**Q: Show your navigation flow.**
A: "Home → add → history → entry/{id} → progress. The NavHost is at
`MainActivity.kt` line 54; each screen is a `composable()`; routes are constants
in `Routes.kt`."

**Q: How do you pass data to the detail screen?**
A: "Through the route: `entry/{entryId}`. I declare `navArgument` (line 77) and
read it with `getLong` (line 80), then look the entry up in the shared
ViewModel."

**Q: Why only one ViewModel? What if it is created inside each screen?**
A: "It would be scoped to each back stack entry, so every screen would have its
own copy. Created once above the NavHost, all screens share it."

**Q: Add a sixth screen live.**
A: "Add `const val ABOUT = "about"` in `Routes.kt`, add
`composable(Routes.ABOUT) { ... }` in the NavHost, and a button that calls
`navController.navigate(Routes.ABOUT)`."

**Q: Change the calorie formula.**
A: "`HealthViewModel.addEntry` uses `steps * 0.04 + minutes * 3`; totals
recompute because they are derived properties."

---

## Quick facts to memorise

| Item | Value |
|---|---|
| SDG | 3.4 |
| Screens | 5 (`home`, `add`, `impact`, `entry/{entryId}`, `entries`) |
| State variables (Add form) | `type`, `steps`, `minutes`, `date`, `note`, `showErrors` |
| Shared state | `HealthViewModel.entries` (mutableStateOf) |
| Theme call | `MainActivity.kt:37`, defined `Theme.kt:77` |
| Primary colour | `#006B5C` |
| NavHost | `MainActivity.kt:54`, detail arg 77–80 |
| Formulas | calories = steps×0.04 + minutes×3; distance = steps×0.7 m |
| Goals | 70,000 steps and 150 active minutes per week |
