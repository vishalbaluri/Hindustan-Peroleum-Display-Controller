Hindustan Petroleum Display Controller

Android application developed in Java for managing Hindustan Petroleum digital display boards through an ESP32-based controller over Wi-Fi.

Overview

Hindustan Petroleum Display Controller is designed to manage digital fuel and information displays used at petroleum stations. The application provides an operator-friendly interface for updating fuel-related information, managing scrolling messages, configuring display content, and communicating with the connected display controller.

The Android application communicates with the display hardware through Wi-Fi, enabling fast and reliable updates to the connected LED display system.

Features

Fuel Information Management

Update fuel-related display information

Manage multiple display values

Real-time content updates

Instant synchronization with the display controller

Scrolling Text Management

Configure scrolling messages

Update announcements and information

Dynamic scrolling content

Real-time message transmission

Display Management

Manage multiple display fields

Modify display content quickly

Send updated information to the display

Refresh display content when required

Device Connectivity

Wi-Fi-based communication with the display controller

ESP32 device connectivity

Network status verification

Reliable communication between Android device and display hardware

Local Data Persistence

Store application configuration locally

Restore saved values after application restart

Maintain display-related settings using local storage

System Architecture

Android Application
|
| Wi-Fi / HTTP
v
ESP32
|
| Display Data
v
LED / Digital Display Board

Technology Stack

Java

Android SDK

Android XML Layouts

Wi-Fi / HTTP

ESP32

SharedPreferences

Gradle / Kotlin DSL

Project Structure

Hindustan-Peroleum-Display-Controller/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/hindustanpetroleum/
│   │   │   ├── res/
│   │   │   ├── keepRules/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md

Requirements

Android Studio

Android SDK

Java 8 or higher

Android device or emulator

ESP32-based display controller

Wi-Fi network

Installation

1. Clone the Repository

git clone git@github.com:vishalbaluri/Hindustan-Peroleum-Display-Controller.git

2. Open the Project

Open Android Studio.

Select Open Existing Project.

Select the cloned project directory.

Allow Gradle synchronization to complete.

3. Connect the Android Device

Connect an Android device using USB debugging or use an Android emulator.

4. Configure the Network

Connect the Android device and ESP32 display controller to the required Wi-Fi network.

5. Build and Run

Build the project and run the application from Android Studio.

Usage

Launch the application.

Configure the required display settings.

Connect the Android device to the same network as the ESP32 controller.

Verify communication with the display controller.

Enter or update fuel/display information.

Configure scrolling messages when required.

Send the updated information to the display controller.

Verify the updated information on the connected display board.

Communication Flow

Operator
|
v
Android Display Controller
|
| HTTP / Wi-Fi
v
ESP32 Display Controller
|
v
Hindustan Petroleum Digital Display

Key Functionalities

Digital display management

Fuel information updates

Scrolling text management

ESP32 communication

Wi-Fi-based display control

Local configuration persistence

Real-time display content updates

Use Cases

Petroleum Station Display Boards

Fuel Price Displays

Fuel Information Boards

Customer Information Displays

Promotional Message Displays

Scrolling LED Information Boards

Security Considerations

Do not commit passwords, API keys, private keys, or other sensitive credentials.

Keep device and network credentials outside source control where possible.

Use appropriate network security controls for production deployments.

Future Enhancements

Centralized multi-station display management

Remote display monitoring

Cloud-based content synchronization

Scheduled display updates

Display health monitoring

Activity and update logs

Support for multiple ESP32 display controllers

Author

Developed for Hindustan Petroleum Digital Display Management System.