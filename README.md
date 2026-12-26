<div align="center">

<img src="public/vigil-icon.png" alt="Vigil App Icon" width="108" />

# Vigil

**Uncompromising Android Task Manager, Escalating Reminders, Exact Alarms & Focus Lockdown**

[![Latest Release](https://img.shields.io/github/v/release/MesbaHossein2010/VigilantTask?style=for-the-badge&color=D94E28&label=Stable)](https://github.com/MesbaHossein2010/VigilantTask/releases/latest)
[![Android](https://img.shields.io/badge/Android-7.0%2B%20(API%2024--37)-14213D?style=for-the-badge&logo=android&logoColor=white)](https://github.com/MesbaHossein2010/VigilantTask)
[![Local-First](https://img.shields.io/badge/Privacy-100%25%20Local--First-0E7C7B?style=for-the-badge)](https://github.com/MesbaHossein2010/VigilantTask#privacy--permissions)
[![License: MIT](https://img.shields.io/badge/License-MIT-success?style=for-the-badge)](LICENSE)

*Most to-do apps politely remind you once, get swiped away, and let important things slip through.*
**Vigil is built for the tasks, deadlines, and focus sessions you refuse to ignore.**

[Download APK](https://github.com/MesbaHossein2010/VigilantTask/releases/latest) · [Features](#deep-dive-into-features) · [Build Locally](#build--development) · [Support](https://t.me/MesbaHossein)

</div>

---

## Why Vigil Exists

Standard reminder apps assume a single quiet notification is enough. In real life, you're busy, distracted, or asleep. Here are the core problems Vigil solves:

| The Problem | How Vigil Solves It |
| :--- | :--- |
| **"I swiped the notification away and completely forgot."** | **Nagging Tasks** keep gently checking in over a flexible time window — escalating automatically from Simple → Pinned → Full-Screen Alarm until done or expired. |
| **"A single alert at 9:00 AM doesn't fit my task."** | Assign a **window** (start → expiration) with a live progress bar and next-nag clock/countdown, or switch to **Super Manual Mode** to schedule uneven custom gaps in any order. |
| **"I tapped off my alarm half-asleep."** | **Full-screen exact alarms** with wake-screen support, custom sounds, vibration patterns, and deliberate **Slide** or **Hold 1.5s** dismissal. |
| **"I keep opening distractions when I'm supposed to work."** | **Focus Lock** blocks selected apps (or locks the whole phone) behind an instant Accessibility shield and optional **early-unlock challenges** like walking real steps or solving hard math. |
| **"I don't know where my study/work hours actually went."** | **Custom Focus Presets** launch your exact timer, app blocklist, and challenge in one tap — and automatically log **Today / Week / Month** focus stats grouped by topic name. |
| **"I don't want another subscription or cloud account."** | **100% local-first** (Room + DataStore) with JSON backup/export and an optional **Bring-Your-Own-Key AI assistant** encrypted on-device with Android Keystore. |

---

## Quick Glance

- **Tasks & Collapsible Flaps** — Clean sections (`Overdue`, `Today`, `Tomorrow`, `Nagging Tasks`, `Upcoming`, `Completed`), custom lists, quick filters, search, sorting, subtasks for regular tasks, and a split **+ Task | Nag** button.
- **Nagging Tasks** — Flexible time windows with live progress bars, exact next-nag times + countdowns on both main cards and Home widgets, automatic escalation curves, and **Super Manual Mode**.
- **Exact-Alarm Clock** — Full-screen ringing alarms, custom sounds, overdue re-notify intervals, simple swipeable pre-reminders (`OK` / `Done`), and flexible snooze.
- **Focus Lock & Topic Analytics** — Full Phone Lockdown or Block Selected Apps (`Select All` + exclude exceptions), 4 anti-cheat unlock challenges, compact Focus Presets, and Today/Week/Month topic charts.
- **Vigil AI (Voice & Text, BYOK)** — Natural-language task creation, editing, preset launching, and smart contextual defaults using your own Gemini or OpenAI-compatible API key.
- **Home Screen Widgets** — Resizable **Vigil Tasks** and **Vigil Next Alarm** widgets synced with your app palette and corner style.
- **Material 3 Craft** — 6 hand-crafted color palettes, dynamic color support, light/dark/system themes, and in-app GitHub release updates.

---

## Deep Dive Into Features

### 1. Nagging Tasks & Escalating Reminders
Some tasks don't belong to a single minute — like finishing a daily streak before midnight, paying a bill by Friday, or calling someone this afternoon.

- **Flexible time windows:** Set an optional start time and expiration (or leave it open-ended for calm 6-hour check-ins). Repeat daily, weekdays, weekly, biweekly, monthly, yearly, or every *N* days to shift the entire window together while tracking streaks.
- **Live progress & next-nag clarity:** Every active nagging card — both inside the app and on the Home screen widget — displays a color-coded progress bar alongside the **exact clock time and live countdown** for the next reminder.
- **Automatic escalation curve:** Tell Vigil how many reminders you want across Simple, Pinned, and Alarm tiers, and it spaces them automatically so urgency builds naturally as expiration nears.
- **Super Manual Mode:** Tucked cleanly at the bottom of the nagging editor when you want total control. Bypass the curve entirely and assign an exact date, time, and delivery type (`Simple`, `Pinned`, or `Alarm`) to each individual reminder in **any order** with uneven custom gaps.
- **No accidental clutter:** Priority is signaled cleanly through edge color strips and checkbox rings (no noisy text tags), and nagging tasks intentionally stay focused without subtasks.

---

### 2. Exact Alarms & Reliable Notifications
When something *must* happen at a specific time, Vigil uses exact Android alarms built to survive Doze and accidental swipes.

- **Full-Screen Priority Alarms:** Wakes the screen with configurable alarm sound, fade-in duration, silent-mode override, custom vibration patterns (`Urgent Pulse`, `Heartbeat`, `Steady Ring`, `Gentle Tap`), and deliberate dismissal modes (**Slide to Dismiss**, **Hold 1.5s**, or **Single Tap**).
- **Simple Pre-Reminders:** Early warning alerts (e.g., `30m`, `15m`, `5m` before) arrive as clean, swipeable notifications with **OK** (dismiss just the warning) and **Done** (complete the task).
- **Overdue Re-Notify:** Regular tasks can automatically re-ping you at a custom minute interval if left overdue.
- **Alarm Guard Protection:** Optional Accessibility guard keeps active ringing alarms on screen until you snooze, complete, or dismiss them.

---

### 3. Focus Lock, Custom Presets & Topic Analytics
Reclaim deep work without flashing loops or easy loopholes.

- **Two blocking modes:**
  - **Full Phone Lockdown:** Bounces Home, Recents, and other apps right back to Focus Lock.
  - **Block Selected Apps:** Keep Phone, Home, and allowed tools usable while shielding distracting apps. Use the prominent **Select All** button in the app picker to block everything at once, then tap out your exceptions.
- **Cellular calls always break through:** Incoming and outgoing phone calls are never blocked — even in Full Phone Lockdown.
- **4 Early-Unlock Challenges** (if you need to exit before the timer ends):
  - **Walk Steps** — 100–600 real verified steps (shakes and twists are rejected by the gait tracker).
  - **Outdoor / Daylight Photos** — 1–4 distinct bright photos verified for daylight luminance and scene texture.
  - **Math Gauntlet** — 5–20 **Hard**, **Brutal**, or **Insane** problems in a row (one mistake resets the streak to zero).
  - **Strict Typing Pledge** — Accurately type a 3–5 sentence commitment with paste disabled and optional reset on typos.
- **Compact Focus Presets:** Save any setup (name, color, duration, mode, blocklist, unlock challenge, guard toggles) in a clean vertical list on the **Session** tab. Tap a row to load it, tap **Play** to launch instantly, tap **Edit** to customize, or hit the inline **Update** button when you tweak a loaded preset.
- **Topic Analytics (`Stats` tab):** Every completed or early-ended session is automatically logged with **Today**, **This Week**, and **This Month** totals grouped by **session name** (case-insensitive, adopting matching preset colors) plus a recent session history log.
- **Celebratory finish flow:** Ending a session naturally plays a completion chime and shows a summary card with one-tap **`+10 Minutes`** and **`Run Again`** buttons that preserve your settings and preset link.

---

### 4. Vigil AI Assistant (Optional · Bring Your Own Key)
Manage tasks and launch focus sessions naturally with voice or text — or send content directly from other apps via the Android **Share Sheet**.

- **Actions it handles:** Create, edit, complete, reschedule, snooze, and delete tasks; manage custom lists; adjust app settings; and **start saved Focus Presets by name** while using real-world context (like automatically recognizing that a daily streak task expires at midnight — without overriding anything you specify explicitly).
- **Provider flexibility:** Works directly with **Google Gemini** (recommended) or any **OpenAI-compatible endpoint** (**OpenRouter**, **Groq**, **OpenAI**, or custom URLs such as **Ollama**).
- **Private key storage:** Your API key is encrypted locally using **AES-256-GCM via Android Keystore** and excluded from Android Auto Backup and Diagnostic Logs. No Vigil server or account sits in between.

---

### 5. Resizable Home Screen Widgets & Material 3 Design
- **Vigil Tasks Widget:** Adaptive compact and expanded views with task completion checkboxes, priority color bars, nagging progress bars, and next-nag countdowns.
- **Vigil Next Alarm Widget:** Keeps your next exact alarm visible with quick-add access.
- **6 Hand-Crafted Palettes:** `Vigil Classic`, `Ocean Slate`, `Forest Sage`, `Sunset Amber`, `Royal Plum`, and `Mono Ink` — plus Android 12+ Dynamic Color and Light / Dark / System modes.

---

### 6. In-App Updater & Local Backups
- **GitHub Releases Updater:** Checks for new APKs directly from this repository and installs in-place while preserving all tasks, lists, presets, and settings.
  - Defaults to the **Stable** channel (update notifications only fire for verified Stable releases).
  - Optional **Unstable / Preview** toggle under **Settings → Updates & Diagnostics** for testing pre-releases.
- **Full JSON Backup & Export:** Export and restore tasks, lists, Focus presets, and session history anytime.
- **Built-in Diagnostic Logs:** View, copy, or share sanitized runtime logs when reporting bugs.

---

## Privacy & Permissions

Vigil is **100% local-first**: there is no login, no telemetry, no analytics SDK, and no cloud task database. Your tasks, lists, presets, focus history, and settings live strictly on your device in Room and DataStore.

| Permission / Service | Why It's Used |
| :--- | :--- |
| **Accessibility Service** *(optional)* | Detects which foreground app is open to enforce Focus Lock shields and keep active ringing alarms on screen. **Never** reads screen text, messages, passwords, or keystrokes. |
| **Exact Alarms & Notifications** | Fires time-critical reminders, nagging escalations, and full-screen alarms on schedule. |
| **Activity Recognition / Camera** *(optional)* | Only requested if you choose **Walk Steps** or **Outdoor / Daylight Photos** as an early-unlock challenge. |
| **Microphone** *(optional)* | Only used when you tap the voice button inside Vigil AI to record a command. |
| **Internet** | Only used for GitHub update checks and optional BYOK Vigil AI requests to the provider you configure. |

---

## Build & Development

### Download a Ready-to-Install APK
Grab the latest verified APK from [**Releases**](https://github.com/MesbaHossein2010/VigilantTask/releases/latest) (signed consistently so updates install right over previous versions without losing data).

### Build Locally
Requires **JDK 21** and Android SDK (API 37 target, minSdk 24 / Android 7.0+).

```bash
git clone https://github.com/MesbaHossein2010/VigilantTask.git
cd VigilantTask
./gradlew :app:assembleDebug
```

> **Release channels:** Automated builds in `.github/workflows/build-apk.yml` read `release-channel.json` (`"channel": "stable"` or `"preview"`, plus `"version"`). To push documentation-only edits without triggering a GitHub Actions APK build, include `[skip ci]` in your commit message.

### Tech Stack
- **Language & UI:** Kotlin, Jetpack Compose, Material Design 3, Navigation Compose
- **Persistence:** Room (SQLite with migrations) & Jetpack DataStore
- **Concurrency:** Kotlin Coroutines & `StateFlow` / `collectAsStateWithLifecycle`
- **System Integration:** `AlarmManager`, Foreground Services, `AccessibilityService`, App Widgets (`RemoteViews`), Android Keystore (`AES-256-GCM`)

---

## Developer & Support

- **Developer:** **BrightLantern**
- **Repository:** [MesbaHossein2010/VigilantTask](https://github.com/MesbaHossein2010/VigilantTask)
- **Telegram Support & Feedback:** [@MesbaHossein](https://t.me/MesbaHossein)

---

## License

Distributed under the **MIT License**. See [`LICENSE`](LICENSE) for details.
