# Jame3i (جامعي) — Academic Tool Rental App

Jame3i is a hybrid Firebase + Offline-First Android app for university students to rent, lend, and share academic tools (textbooks, calculators, lab gear, electronics, and engineering kits) safely on campus.

- Course: Software Engineering — UCAS
- Instructor: Eng. Ansam Al-Shaer
- Submission Date: December 22, 2026

## Team Members
- Eman Emad Al-Najjar (220234866) — Product Owner — @Eman3mad
- Afnan Mohammed Haniya (220235111) — Scrum Master — @Afnan-Haniya
- Enass Shaban Skaik (220231322) — Developer — @EnassSkaik

## Core Features
- Student registration and login via Firebase Auth & Cloud Firestore with Room DB offline caching.
- Browse, add, edit, delete, and bookmark academic tools with categories and prices.
- Offline search by name, category, or description.
- Daily, Weekly, or Semester rental periods with return reminders and safe campus meetup points.
- One-tap Call, SMS, and WhatsApp contact, plus accept/reject rental requests.
- Offline digital rental contract summary with Share Intent.

## Tech Stack
- Android: Java, XML, Material Design 3, ViewBinding
- Architecture: MVVM (ViewModel, LiveData, Repository)
- Backend & Storage: Firebase Auth, Cloud Firestore, Room DB (SQLite), SharedPreferences
- Testing & Tools: JUnit 4, Espresso, Git/GitHub, GitHub Projects

## Testing Strategy (TDD)
We follow Test-Driven Development (TDD) for our User Stories:
1. Red: Write failing JUnit 4 / Espresso tests based on Acceptance Criteria before writing code.
2. Green: Write minimal code to make the tests pass.
3. Refactor: Clean up and optimize the code while keeping tests green.

Target test coverage is ≥ 70% before Sprint 5.

## Sprints
- Sprint 1: Setup, docs, Academic Teal theme, Splash & Onboarding.
- Sprint 2: Firebase Auth + Room sync, Login/Register & Marketplace (US01–US05).
- Sprint 3: Descriptions, Favorites, Edit/Delete & Offline Search (US06–US10).
- Sprint 4: Rental periods, Meetups, Reminders, Contact & Requests (US11–US14).
- Sprint 5: Digital Contract (US15), UI polish & testing (≥70%).
- Sprint 6: Final QA, bug fixing, docs, demo video & presentation.
