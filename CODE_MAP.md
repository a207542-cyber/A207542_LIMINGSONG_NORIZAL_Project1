# Code map — where each line is **and what it does** (Project 1: FitTrack)

How to jump: open the file (**Ctrl+Shift+N**), press **Ctrl+G**, type the line
number. Or press **Ctrl+F** and search the keyword — safer, because line numbers
move when the file changes.

---

## Lab 1 — UI components

| File : line | Code on that line | What it does (EN) | 作用（中文） |
|---|---|---|---|
| `HomeScreen.kt:59` | `Column(` | Stacks the whole page vertically: title, cards, buttons, recent list. | 把整页从上到下排：标题、卡片、按钮、最近记录。 |
| `HomeScreen.kt:64` | `.padding(horizontal = 16.dp, vertical = 20.dp),` | Adds space around the content so it does not touch the screen edges. | 给内容加外边距，不贴屏幕边缘。 |
| `HomeScreen.kt:94` | `Image(` | Shows the SDG badge picture from `R.drawable.award_icon`. | 显示 SDG 徽章图片（来自 drawable）。 |
| `HomeScreen.kt:95` | `painter = painterResource(id = R.drawable.award_icon),` | Loads the image resource into the Image composable. | 把图片资源加载进 Image。 |
| `HomeScreen.kt:97` | `modifier = Modifier.size(44.dp),` | Fixes the image size to 44dp. | 把图片固定为 44dp。 |
| `HomeScreen.kt:160` | `Row(` | Puts the History and Progress buttons side by side. | 让 History 和 Progress 两个按钮左右并排。 |
| `HomeScreen.kt:166` | `modifier = Modifier.weight(1f)` | Gives both buttons the same width. | 两个按钮各占一半宽度。 |
| `AddEntryScreen.kt:101` | `Box(modifier = Modifier.fillMaxWidth()) {` | Container that lets the dropdown menu open on top of the button. | 让下拉菜单能叠在按钮上方展开。 |

Say: "In `HomeScreen.kt`, a `Column` at line 59 arranges the page vertically, an
`Image` at line 94 shows the SDG badge, and a `Row` at line 160 puts the two
buttons side by side."

---

## Lab 2 — state and interaction

| File : line | Code on that line | What it does (EN) | 作用（中文） |
|---|---|---|---|
| `AddEntryScreen.kt:56` | `var type by remember { mutableStateOf(ActivityTypes.ALL.first()) }` | Remembers the chosen activity type (Walking by default). | 记住用户选的活动类型，默认 Walking。 |
| `AddEntryScreen.kt:57` | `var steps by remember { mutableStateOf("") }` | Holds the text typed in the Steps field; changing it redraws the screen. | 保存 Steps 输入框的文字，变化时自动刷新界面。 |
| `AddEntryScreen.kt:58` | `var minutes by remember { mutableStateOf("") }` | Holds the Active minutes input. | 保存活跃分钟输入。 |
| `AddEntryScreen.kt:59` | `var date by remember { mutableStateOf(HealthViewModel.todayLabel()) }` | Holds the date, pre-filled with today. | 保存日期，默认今天。 |
| `AddEntryScreen.kt:60` | `var note by remember { mutableStateOf("") }` | Holds the optional note. | 保存可选备注。 |
| `AddEntryScreen.kt:63` | `var showErrors by remember { mutableStateOf(false) }` | Turns on the red error messages only after the user presses Save. | 点了 Save 之后才显示红色错误提示。 |
| `AddEntryScreen.kt:71` | `showErrors = true` | Enables validation display. | 打开校验显示。 |
| `AddEntryScreen.kt:72-73` | `if (stepsValue == null ...) return` | Stops saving when the input is invalid. | 输入不合法时中止保存。 |
| `AddEntryScreen.kt:75` | `viewModel.addEntry(` | Sends the new activity to the shared ViewModel. | 把新活动交给共享 ViewModel。 |

Say: "On the Add screen, `remember { mutableStateOf("") }` at lines 56–63 keeps
what the user types; when Save is pressed, the ViewModel adds the activity."

---

## Lab 3 — Material theme, Card, animation

| File : line | Code on that line | What it does (EN) | 作用（中文） |
|---|---|---|---|
| `MainActivity.kt:37` | `A207542_LIMINGSONG_NORIZAL_Project1Theme {` | Wraps the whole app so every screen uses my theme. | 包住整个 App，所有屏幕都用我的主题。 |
| `Theme.kt:77` | `fun A207542_LIMINGSONG_NORIZAL_Project1Theme(` | Defines the theme function (dark/light mode + typography + shapes). | 定义主题：深/浅色、字体、圆角。 |
| `Theme.kt:82` | `val colorScheme = when {` | Chooses the colour scheme (dynamic colour, dark or light). | 选择配色方案（动态色/深色/浅色）。 |
| `Theme.kt:99` | `MaterialTheme(` | Provides the colours, typography and shapes to all children. | 把颜色、字体、形状提供给所有子组件。 |
| `Color.kt:5` | `val primaryLight = Color(0xFF006B5C)` | The brand colour used by buttons, pills and progress bars. | 品牌主色，按钮/标签/进度条都用它。 |
| `ImpactScreen.kt:189` | `ExpandableInfoCard(` | A card that expands and collapses with animation. | 可展开/收起的动画卡片。 |

Say: "The theme is defined in `Theme.kt` line 77 and applied in
`MainActivity.kt` line 37; `Color.kt` line 5 holds the primary colour `#006B5C`."

---

## Lab 4 — Navigation Compose + ViewModel

| File : line | Code on that line | What it does (EN) | 作用（中文） |
|---|---|---|---|
| `MainActivity.kt:54` | `NavHost(` | Hosts the navigation graph and swaps the visible screen. | 承载导航图，切换当前显示的屏幕。 |
| `MainActivity.kt:56` | `startDestination = Routes.HOME` | Sets Home as the first screen when the app opens. | 设置 App 打开时的第一个屏幕。 |
| `MainActivity.kt:59` | `composable(Routes.HOME) {` | Registers the Home route and its screen. | 注册 Home 路由和对应屏幕。 |
| `MainActivity.kt:77` | `navArgument(Routes.ENTRY_ID) { type = NavType.LongType }` | Declares that the detail route expects a Long `entryId`. | 声明详情路由需要一个 Long 型 entryId。 |
| `MainActivity.kt:80` | `val entryId = backStackEntry.arguments?.getLong(Routes.ENTRY_ID) ?: 0L` | Reads the id from the route and passes it to the detail screen. | 从路由读取 id，传给详情页。 |
| `HomeScreen.kt:154` | `navController.navigate(Routes.ADD)` | Moves from Home to the Add screen. | 从 Home 跳到 Add 屏幕。 |
| `HealthViewModel.kt:26` | `var entries by mutableStateOf<List<ActivityEntry>>(emptyList())` | The single list of activities shared by all screens. | 所有屏幕共享的活动列表。 |
| `HealthViewModel.kt:32` | `fun addEntry(` | Adds one activity and triggers recomposition on every screen. | 添加一条活动，让所有屏幕自动刷新。 |

Say: "`MainActivity.kt` line 54 is the `NavHost`; the detail route is
`entry/{entryId}`, declared at line 77 and read at line 80; the shared list is
`HealthViewModel.entries` at line 26."

---

## One-line summaries (if the lecturer asks "what does this code do?")

- `Column` — arranges children vertically.
- `Row` — arranges children horizontally.
- `Box` — stacks children; used to anchor the dropdown menu.
- `Modifier` — changes size, padding, spacing and weight.
- `Text` / `Image` — display text / a picture.
- `remember { mutableStateOf(...) }` — keeps a value and redraws when it changes.
- Theme call — applies colours, fonts and shapes to every screen.
- `NavHost` + `composable` — defines the screens and switches between them.
- `navArgument` + `getLong` — passes and reads the `entryId`.
- `mutableStateOf` in the ViewModel — data shared by all screens.
