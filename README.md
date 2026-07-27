# OIBSIP
Java Development Project
# 🚆 Online Reservation System

A Java Swing-based Online Reservation System that allows users to securely log in, reserve train tickets, and cancel bookings using a unique PNR number. The application uses JDBC to connect with a MySQL database and provides a simple desktop interface for reservation management.

---

## 📌 Features

### 🔐 Login System
- User authentication using username and password
- Invalid login detection
- Secure database validation using JDBC

### 🎫 Reservation Module
- Book train tickets
- Auto-generate unique PNR number
- Auto-populate train name from train number
- Store reservation details in MySQL
- Display booking confirmation

### ❌ Cancellation Module
- Search reservation using PNR number
- Display complete booking details
- Confirmation dialog before cancellation
- Delete reservation from the database

### ✅ Input Validation
- Required field validation
- Numeric train number validation
- Date format validation (`yyyy-MM-dd`)
- Invalid data handling with user-friendly messages

---

## 🛠️ Technologies Used

- Java
- Java Swing (GUI)
- JDBC
- MySQL
- Eclipse IDE

---

## 📂 Project Structure

```
Online_Reservation_System
│
├── online_Reservation_System
│   ├── Login.java
│   ├── ReservationForm.java
│   ├── CancellationForm.java
│   └── Main.java
│
├── online_Reservation_System_DB
│   └── DBConnection.java
│
├── online_Reservation_System_Dao
│   ├── LoginDao.java
│   ├── ReservationDao.java
│   └── TrainDao.java
│
├── online_Reservation_System_Model
│   └── Reservation.java
│
├── online_Reservation_System_Util
│   └── PNRGenerator.java
│
└── mysql-connector-j.jar
```

---

## 🗄️ Database

Database Name:

```
reservation_system
```

### Tables

### users

| Column | Type |
|---------|------|
| username | VARCHAR(50) |
| password | VARCHAR(50) |

---

### trains

| Column | Type |
|---------|------|
| train_number | INT |
| train_name | VARCHAR(100) |

---

### reservations

| Column | Type |
|---------|------|
| pnr | VARCHAR(20) |
| passenger_name | VARCHAR(100) |
| train_number | INT |
| train_name | VARCHAR(100) |
| class_type | VARCHAR(50) |
| journey_date | DATE |
| source_station | VARCHAR(100) |
| destination_station | VARCHAR(100) |

---

## 📸 Application Workflow

```
Login
   │
   ▼
Reservation Form
   │
   ├── Book Ticket
   │
   └── Cancellation
          │
          ▼
Fetch Booking by PNR
          │
          ▼
Confirm Cancellation
```

---

## 🎯 Key Functionalities

- Secure Login
- Ticket Reservation
- Auto PNR Generation
- Train Name Auto-Fetch
- Booking Confirmation
- Reservation Cancellation
- MySQL Database Connectivity
- Form Validation
- User-Friendly Swing Interface

---

## 🔮 Future Enhancements

- User Registration
- Password Encryption
- Admin Dashboard
- Seat Availability
- Fare Calculation
- Print Ticket (PDF)
- Email/SMS Notification
- Search Trains by Source & Destination
- Date Picker Calendar
- Booking History

---

## 👩‍💻 Author

**Sakshi Karanjekar**

GitHub: https://github.com/sakshikaranjekar9

LinkedIn: https://linkedin.com/in/sakshi-karanjekar

---

