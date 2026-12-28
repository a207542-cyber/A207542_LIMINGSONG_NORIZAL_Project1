# Project 1 — Simple 3-minute script (FitTrack, SDG 3)

Short sentences, easy words. **English first, Chinese below.**

---

## 0:00–0:20 — Start

**EN**
> "Good morning. My name is Li Ming Song. My matric number is A207542.
> My project is called **FitTrack**. It is about **SDG 3: good health and
> well-being**."

**中文**
> 早上好，我是李明松，学号 A207542。我的项目叫 **FitTrack**，主题是 **SDG 3：良好健康与福祉**。

---

## 0:20–0:45 — Problem

**EN**
> "Many people in Malaysia do not move enough. They sit for many hours.
> They do not know how many steps they walk in a week. This can cause health
> problems, like diabetes and heart disease.
> My app helps people see their activity. It is simple: you add what you did,
> and the app shows the numbers."

**中文**
> 马来西亚有很多人运动不够，一坐就是好几个小时，也不知道自己一周走了多少步。这会带来健康问题，比如糖尿病和心脏病。
> 我的 App 帮人看见自己的活动量。用法很简单：你记录做了什么，App 就显示数字。

---

## 0:45–1:45 — Demo

**EN**
> "This is **screen 1, Home**. It shows my SDG message and my weekly totals.
> I press **Add Activity**. *(tap)*
>
> This is **screen 2**. I choose *Walking*. I type `5000` steps and `40`
> minutes. I press **Save**. *(tap)*
>
> Now the app opens **screen 5, History**. My new activity is here. This works
> because all screens use the same ViewModel.
>
> I tap the activity. This is **screen 4, Details**. It shows the distance and
> calories for this activity.
>
> I go back to Home. The totals change. Then I open **screen 3, Progress**.
> It shows my two weekly goals: 70,000 steps and 150 active minutes."

**中文**
> 这是**第 1 屏 Home**，显示 SDG 信息和本周统计。我点 **Add Activity**。（点）
>
> 这是**第 2 屏**。我选 *Walking*，输入 `5000` 步、`40` 分钟，然后点 **Save**。（点）
>
> App 现在打开**第 5 屏 History**，新记录已经在这里。这是因为所有屏幕用的是同一个 ViewModel。
>
> 我点这条记录，进入**第 4 屏 Details**，显示这一条的距离和卡路里。
>
> 回到 Home，数字变了。再打开**第 3 屏 Progress**，显示两个周目标：70,000 步和 150 活跃分钟。

---

## 1:45–2:45 — Lab 1 to Lab 4

**EN**
> "Now I will show how I used Lab 1 to Lab 4.
>
> **Lab 1 is UI.** I use Column, Row, Box, Text, Image, and Modifier.
> In `HomeScreen.kt`, the home screen is a Column at line 59. The SDG picture
> is an Image at line 94. The two buttons are in a Row at line 160.
>
> **Lab 2 is state.** In the Add screen (`AddEntryScreen.kt`), I use `remember`
> and `mutableStateOf`. My state variables are `type`, `steps`, `minutes`,
> `date`, `note`, and `showErrors`. They are at lines 56 to 63.
>
> **Lab 3 is theme.** I call my theme in `MainActivity.kt` at line 37.
> The theme is in `Theme.kt` at line 77. My main colour is `#006B5C` in
> `Color.kt`. I also use Card and animation.
>
> **Lab 4 is navigation.** In `MainActivity.kt`, my NavHost is at line 54.
> It has five screens. The detail screen uses the route `entry/{entryId}`.
> I declare it at line 77 and read it at line 80. I have one ViewModel, so all
> screens share the data."

**中文**
> 现在我说明怎么用到 Lab 1 到 Lab 4。
>
> **Lab 1 是 UI**：我用 Column、Row、Box、Text、Image 和 Modifier。Home 是第 59 行的 Column，SDG 图片是第 94 行的 Image。
>
> **Lab 2 是状态**：Add 页用 `remember` 和 `mutableStateOf`。状态变量是 `type`、`steps`、`minutes`、`date`、`note`、`showErrors`，在第 56–63 行。
>
> **Lab 3 是主题**：在 `MainActivity` 第 37 行调用主题，主题定义在 `Theme.kt` 第 77 行，主色 `#006B5C` 在 `Color.kt`。我也用了 Card 和动画。
>
> **Lab 4 是导航**：NavHost 在第 54 行，有五个屏幕。详情页用路由 `entry/{entryId}`，第 77 行声明，第 80 行读取。只有一个 ViewModel，所有屏幕共享数据。

---

## 2:45–3:00 — End

**EN**
> "FitTrack helps people see their activity and reach their weekly goals.
> Thank you. I am ready for your question."

**中文**
> FitTrack 帮人看见自己的活动量，并完成每周目标。谢谢，我准备好回答问题了。

---

## Short answers for the question (simple English)

**Q: Why Column here and Row there?**
> "Column puts things up and down. Row puts things left and right. The home
> screen is a Column. The two buttons are in a Row."

**Q: What is your state variable?**
> "In the Add screen, `steps` and `minutes` are state. They use
> `remember { mutableStateOf("") }`."

**Q: Where is your theme?**
> "The theme is in `Theme.kt` line 77. I call it in `MainActivity` line 37.
> The main colour is #006B5C."

**Q: How do you pass data to the detail screen?**
> "I use the route `entry/{entryId}`. I read it with `getLong` and then find
> the activity in the ViewModel."

**Q: How do you add a new screen?**
> "I add a route in `Routes.kt`, add a `composable` in the NavHost, and add a
> button that calls `navigate`."

**Q: Where is your ViewModel?**
> "It is `HealthViewModel`. It is created once above the NavHost, so all five
> screens use the same data."

---

## Remember these numbers

| Thing | Value |
|---|---|
| SDG | 3.4 |
| Screens | 5 |
| Home Column | line 59 |
| SDG Image | line 94 |
| State variables | lines 56–63 |
| Theme call / define | `MainActivity.kt:37` / `Theme.kt:77` |
| Primary colour | #006B5C |
| NavHost / route arg | line 54 / lines 77–80 |
| Goals | 70,000 steps, 150 minutes |
