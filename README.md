# Student Counter App (Firebase Cloud Firestore)

**Course:** Mobile Application Development (CS02310) - Assignment 04
**Name:** Tayyaba Khalid  |  **SAP ID:** 70144734  |  **Section:** W

## Objective
Ek Android application banana jo student records Firebase Cloud Firestore mein save kare.
Har student ko sequential document ID milti hai (Student-01, Student-02, Student-03, ...),
aur saved records app mein dobara retrieve karke dikhaye jate hain.

## Features
- Student Name aur Section ka input screen (XML layout)
- Validation: khali field par save nahi hota, clear message dikhta hai
- Firestore `students` collection mein save, document ID format `Student-XX`
- Persistent counter: Firestore document `counters/studentCounter` (field `next`) mein save hota hai,
  is liye app band/dobara khulne par bhi sequence jari rehti hai
- Counter sirf successful write ke baad barhta hai (Firestore transaction se)
- Success / failure messages, successful save ke baad fields clear
- "View Students" screen: ID, name aur section ki list; empty collection aur read failure ke messages

## Tools / Technologies
Android Studio, Java, XML, Firebase Cloud Firestore, Git & GitHub

## Setup Steps
1. Repository clone karein aur Android Studio mein open karein.
2. [Firebase Console](https://console.firebase.google.com) mein apna project banayein.
3. Project mein **Firestore Database** create karein (development ke liye test mode).
4. Firebase mein Android app register karein, package name: `com.example.studentcounter`.
5. Download hui **`google-services.json`** file ko **`app/`** folder mein rakhein
   (`StudentCounter/app/google-services.json`). Ye file private hai aur `.gitignore` ki wajah se
   repository mein shamil nahi hai.
6. Gradle sync karein aur app emulator/phone par run karein (internet zaroori hai).

> Note: Test-mode Firestore rules sirf development ke liye hain, production ke liye munasib nahi.

## Screenshots
| Input Screen | Students List | Firebase Console |
|---|---|---|
| ![input](screenshots/input.png) | ![list](screenshots/list.png) | ![firebase](screenshots/firebase.png) |

## Building without a local Android Studio (optional)
The workflow in `.github/workflows/build-apk.yml` builds a debug APK on GitHub Actions.
Add your Firebase file as a repository secret named `GOOGLE_SERVICES_JSON_BASE64`
(the base64 text of `google-services.json`), then run the workflow from the Actions tab
and download the APK from the run's artifacts.
