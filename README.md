## Overview
This project is an Android game application developed as part of a university **User Interface Development** course.

The game is a simple arcade-style application in which the player controls a mouse and aims to achieve the highest possible score.

The mouse must avoid falling obstacles (cats). Each collision reduces a life, and after three crashes the game ends.  
Collectible objects (cheese) appear during gameplay and grant bonus points when collected.

The project combines UI interaction, sensors, media, persistent storage, GPS, and Google Maps integration, following the architectural and coding conventions required in the course.
---

## Game Description
- The player moves a mouse horizontally across the screen.
- Falling obstacles (cats) must be avoided.
- Each collision with a cat counts as a crash.
- After three crashes, the game ends.
- Collectible items (cheese) appear during gameplay.
- Collecting cheese rewards the player with bonus points.

---

## Main Features
- 🎮 Arcade gameplay with scoring and game-over logic  
- 📱 Two control options:
  - On-screen buttons  
  - Device tilt using the accelerometer  
- 🎯 Bonus points for collecting cheese  
- 🎵 Background music and sound effects  
- 📍 GPS-based highscore locations  
- 🗺️ Highscores screen combining:
  - Score table (RecyclerView)
  - Google Map view  
- 💾 Local data persistence using SharedPreferences  
- 🧱 UI built with XML layouts and ViewBinding  

---

## Architecture
The project is structured to maintain a clear separation of responsibilities.

### Activities
- Handle UI rendering and user interaction
- Manage navigation between screens
- Do not directly access system services or data storage

### Managers & Utilities
- Encapsulate access to Android system services:
  - Sensors
  - Sound and media
  - Location (GPS)
  - SharedPreferences
- Used to keep Activities clean and focused on UI logic

### Fragments
- The Highscores screen is divided into two fragments:
  - Highscore list fragment
  - Google Maps fragment
- Interaction between fragments is coordinated by the hosting Activity

---

## Google Maps API Key
For security reasons, the Google Maps API key is **not included** in this repository.

To enable Maps functionality locally:
1. Generate your own Google Maps API key
2. Add it to the project configuration
3. Rebuild the project

This prevents sensitive credentials from being exposed.

---

## Technologies Used
- Kotlin
- Android SDK
- Google Maps SDK for Android
- ViewBinding
- SharedPreferences
- SensorManager (Accelerometer)
- MediaPlayer / SoundPool

---

## Running the Project
1. Clone the repository
2. Open it in Android Studio
3. Configure a valid Google Maps API key
4. Sync Gradle and run on an emulator or physical device

---
### Menu Screen
<img src="https://github.com/user-attachments/assets/41545f34-7f1f-44c7-8bf1-b2f6482923b5" width="250"/>

### Game Screen
<img src="https://github.com/user-attachments/assets/96acfbfb-9501-48f6-9740-9e06b8987f08" width="250"/>

### Game Over Screen
<img src="https://github.com/user-attachments/assets/11f0dca2-2df0-443c-8ef1-4d2fd999e7d5" width="250"/>

### High Scores Screen
<img src="https://github.com/user-attachments/assets/2865b19d-1ee9-4fa2-b500-909f29f0a3a2" width="250"/>

