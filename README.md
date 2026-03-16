# TripPlanner – Motorcycle Group Ride Coordination App

TripPlanner is an Android application designed to help motorcycle riders coordinate during group rides. The application enables riders to share locations, navigate routes, communicate with group members, and manage trip participants.

The idea was inspired by real-world challenges faced during group motorcycle rides where riders often get separated due to traffic, navigation confusion, or different riding speeds. TripPlanner was designed to improve coordination and safety during such rides.

---

## Problem Statement

During long motorcycle group rides, riders often face several coordination problems:

* Riders may get separated due to traffic or navigation issues
* Communication becomes difficult while riding
* Not all riders are aware of the planned route
* It becomes hard to track the location of group members

TripPlanner aims to solve these problems by providing navigation support, location tracking, and communication features for riders.

---

## Features

### User Authentication

Users can register and log in to access the application.

### Admin and Rider Roles

The system supports two types of users:

* **Admin** – Manages trip groups and adds riders
* **Riders** – Join groups and participate in trips

### Group Ride Management

Admins can create ride groups and add riders to the trip.

### GPS Location Tracking

The application retrieves the current location of riders using Android GPS services.

### Google Maps Navigation

Routes between start and destination locations are displayed using the Google Maps Directions API.

### Group Member Location Display

Riders in the same group can view the approximate locations of other riders on the map.

### Messaging System

Users can send messages to other riders within the group.

### Predefined Message Templates

Quick message templates are available for common ride communication.

---

## Tech Stack

**Programming Language**

* Java

**Mobile Framework**

* Android SDK

**Maps and Navigation**

* Google Maps SDK
* Google Directions API

**Location Services**

* Android Location Manager (GPS)

**Database**

* MySQL Cloud Database

**Networking**

* HTTP Connections

**Background Processing**

* AsyncTask

---

## Project Architecture

```
TripPlanner
│
├── Authentication
│   ├── LoginActivity
│   ├── AdminLoginActivity
│   └── RegisterActivity
│
├── Trip Management
│   ├── AdminActivity
│   ├── AddMember
│   └── UserActivity
│
├── Navigation
│   ├── Direction_A
│   ├── Direction_A1
│   ├── FetchURL
│   ├── DataParser
│   └── PointsParser
│
├── Location Tracking
│   └── GPSTracker
│
└── Messaging
    ├── Message
    ├── MessageAdapter
    ├── Templates
    └── TemplateAdapter
```

---

## Application Workflow

1. The application starts with a splash screen.
2. The user selects login type:

   * Admin Login
   * Rider Login
3. The admin can create and manage trip groups.
4. Riders join the trip group.
5. Riders can view navigation routes using Google Maps.
6. Riders can communicate through the messaging system.
7. Group members’ locations are displayed on the map.

---

## Installation

1. Clone the repository

```
git clone https://github.com/your-username/tripplanner.git
```

2. Open the project in **Android Studio**.

3. Configure the **Google Maps API Key**.

4. Build and run the application on an **Android device or emulator**.

---

## Future Improvements

* Replace direct MySQL connection with a REST API backend
* Implement real-time location sharing using Firebase
* Add push notifications for ride alerts
* Improve UI and ride dashboard
* Add emergency contact and crash detection features

---

## Author

**Bhuvanesh**


