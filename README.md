# Hindustan Petroleum Display Controller

Android application developed in Java for monitoring and managing Hindustan Petroleum digital display systems using ESP32-based IoT devices and Wi-Fi communication.

---

## Overview

Hindustan Petroleum Display Controller is an Android-based display management solution designed to control and update digital display boards used in petroleum stations.

The application provides an operator-friendly interface for managing display information, updating fuel-related content, controlling scrolling messages, monitoring ESP32 connectivity, and synchronizing information with the connected digital display system.

The system is suitable for petroleum stations, fuel price displays, customer information boards, promotional displays, and other LED-based digital signage applications.

---

## Features

### Real-Time Display Management

* Real-time display content updates
* Multiple display field management
* Instant content synchronization
* Dynamic display refresh

### Fuel Information Management

* Fuel-related information display
* Display value management
* Real-time information updates
* Quick modification of display values

### Scrolling Text Management

* Dynamic scrolling text support
* Real-time scrolling message updates
* Promotional message display
* Customer information announcements

### ESP32 Device Communication

* ESP32-based display controller integration
* Wi-Fi-based device communication
* Device connectivity monitoring
* Real-time data transmission

### Display Status Monitoring

* Device connection status
* Network connectivity monitoring
* Display communication status
* Instant connection verification

### Dashboard Interface

* User-friendly Android interface
* Display information management
* Configuration controls
* Real-time status information

### Local Configuration Storage

* SharedPreferences integration
* Persistent application settings
* Automatic configuration restoration
* Local display data storage

---

## Technology Stack

### Frontend

* Android XML Layouts
* Material Design Components

### Backend Logic

* Java

### Communication

* Wi-Fi
* HTTP Communication
* ESP32

### Local Storage

* SharedPreferences

### IoT Device

* ESP32-based Display Controller

---

## Architecture

```text
Android Application
        │
        │ Wi-Fi / HTTP
        ▼
ESP32 Display Controller
        │
        │ Display Data
        ▼
Hindustan Petroleum
Digital Display Board
```

---

## Project Structure

```text
app/
├── src/main/java
│   ├── MainActivity.java
│   ├── SettingsActivity.java
│   ├── DisplayData.java
│   ├── NetworkManager.java
│   └── Utility Classes
│
├── src/main/res
│   ├── layout
│   ├── drawable
│   ├── anim
│   ├── values
│   └── mipmap
│
├── AndroidManifest.xml
└── build.gradle.kts
```

---

## Requirements

* Android Studio
* Android SDK 24+
* Java 8+
* ESP32 Device
* Digital Display Board
* Wi-Fi Network
* Android Device or Emulator

---

## Installation

### Clone Repository

```bash
git clone git@github.com:vishalbaluri/Hindustan-Peroleum-Display-Controller.git
```

### Open Project

1. Open the project in Android Studio.
2. Select **Open Existing Project**.
3. Select the cloned project directory.
4. Allow Gradle synchronization to complete.

### Configure Device

1. Power on the ESP32 display controller.
2. Connect the Android device to the required Wi-Fi network.
3. Ensure communication between the Android application and ESP32 controller.

### Build Project

```bash
./gradlew build
```

### Run Application

1. Connect an Android device or start an emulator.
2. Build the application.
3. Launch the application.
4. Verify communication with the ESP32 display controller.

---

## Usage

### Step 1

Launch the application.

### Step 2

Connect the Android device to the required Wi-Fi network.

### Step 3

Verify the ESP32 display controller connection.

### Step 4

Enter or update the required display information.

### Step 5

Configure scrolling messages or announcements if required.

### Step 6

Send the updated information to the display controller.

### Step 7

Verify the updated information on the Hindustan Petroleum digital display.

### Step 8

Modify and resend the information whenever an update is required.

---

## Permissions Used

* INTERNET
* ACCESS_NETWORK_STATE
* ACCESS_WIFI_STATE

---

## Key Functionalities

* Digital display management
* Fuel information management
* Scrolling text management
* Real-time display updates
* ESP32 integration
* Wi-Fi communication
* Device connectivity monitoring
* Local configuration persistence

---

## Use Cases

* Petroleum Station Display Boards
* Fuel Price Displays
* Fuel Information Boards
* Customer Information Displays
* Promotional Message Displays
* Digital LED Signage
* Petroleum Station Announcements

---

## Future Enhancements

* Remote display monitoring
* Multiple display controller support
* Centralized station management
* Cloud-based display synchronization
* Scheduled display updates
* Display health monitoring
* Update and activity logs

---

## Security Notes

* Never commit passwords or private credentials.
* Do not expose production device credentials in the source code.
* Secure ESP32 communication in production environments.
* Restrict access to display control functionality.
* Use appropriate network security configurations.

---

## Author

Developed for Hindustan Petroleum Digital Display Management System.
