# 🏨 Hotel Reservation System (JavaFX + Maven)

A modern desktop **Hotel Reservation System** built using **JavaFX**, **Maven**, and **Object-Oriented Programming (OOP)**.  
The system allows users to book, manage, and cancel hotel reservations with file-based persistence and a professional GUI.

---

## 📌 Features

- 🏨 Room Categories (Standard, Deluxe, Suite)
- 🔍 Search & Book available rooms
- ❌ Cancel reservations
- 💳 Payment simulation system
- 📋 View all reservations in a table
- 💾 File-based storage (no database required)
- 🔄 Automatic room availability updates
- 🎨 Professional JavaFX UI with CSS styling
- 🧠 Clean OOP architecture (Model–Service–UI separation)

---

## 🧱 Tech Stack

- Java 17+
- JavaFX 21
- Maven
- File I/O (BufferedReader / BufferedWriter)
- CSS (JavaFX styling)

---

## 📁 Project Structure
```
HotelReservationSystem
│
├── data/
│ └── reservations.txt
│
├── src/main/java/com/hotel
│ ├── Main.java
│ │
│ ├── model
│ │ ├── Room.java
│ │ ├── RoomCategory.java
│ │ ├── Reservation.java
│ │ └── Payment.java
│ │
│ ├── service
│ │ ├── HotelService.java
│ │ ├── ReservationService.java
│ │ └── PaymentService.java
│ │
│ ├── storage
│ │ └── FileManager.java
│ │
│ ├── ui
│ │ ├── DashboardView.java
│ │ ├── BookingView.java
│ │ ├── ReservationView.java
│ │ └── PaymentView.java
│ │
│ └── util
│ └── Constants.java
│
├── src/main/resources/styles
│ └── style.css
│
└── pom.xml
```

---

## 🚀 How to Run

### 1️⃣ Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/hotel-reservation-system.git
```
### 2️⃣ Open in IntelliJ IDEA
- Import as a Maven Project
- Wait for dependencies to load
```bash
mvn clean javafx:run
```
---

## 🖥️ Application Overview
### 🏠 Dashboard
Main navigation screen:

- Book Room
- View Reservations
- Exit System

---

## 🛏️ Booking System
- Enter customer name
- Select room category
- Choose number of days
- Book available rooms instantly

---

## 💳 Payment System
- Simulated payment processing
- Supports Card / Cash / Bank Transfer
- Marks reservation as paid

---

## 📋 Reservation Management
- View all bookings in a table
- Cancel reservations
- Automatically frees rooms

---

## 👨‍💻 Author

## Redjan Kola

- JavaFX Desktop Application Project
- Built for learning OOP, UI design, and file handling
