# Online Examination System

A GUI-based **Online Examination System** developed using **Java and Swing**.  
The application provides a complete examination workflow where students can log in, update their profile, attend a timed multiple-choice examination, navigate between questions, submit the exam, and view their results.

---

## 📌 Project Overview

The Online Examination System is a desktop-based Java application designed to simulate an online examination environment.

Students can:

- Log in using their username and password.
- Update their display name and password before starting the exam.
- Attempt multiple-choice questions.
- Navigate between questions using Next and Previous buttons.
- Monitor the remaining examination time.
- Submit the exam manually.
- Get automatically submitted when the timer reaches zero.
- View their score and answer breakdown.
- Logout and return to the login screen.

The application uses **Java Swing JFrame-based screens** for the graphical user interface.

---

## 🎯 Objectives

The main objectives of this project are:

- To develop a user-friendly GUI-based examination system.
- To implement student authentication.
- To provide a timed MCQ examination.
- To implement question navigation.
- To automatically submit the exam when the time expires.
- To calculate and display examination results.
- To demonstrate Java Swing GUI programming and event handling.

---

## 🚀 Features

### 1. Student Login

- Username and password authentication.
- Login validation.
- Error message for invalid credentials.
- Successful login redirects the student to the profile screen.

### 2. Profile Update

Before starting the examination, students can:

- Update their display name.
- Change their password.
- Continue to the examination after updating their profile.

### 3. Online Examination

The examination interface provides:

- Multiple-choice questions.
- Four options for every question.
- One question displayed at a time.
- Question numbering.
- Student name display.
- Radio buttons for answer selection.

### 4. Question Navigation

Students can move through the examination using:

- **Previous** button
- **Next** button

Selected answers are stored while navigating through the questions.

### 5. Countdown Timer

The exam includes a countdown timer.

- Examination duration: **30 minutes**
- Timer is displayed continuously.
- The timer counts down every second.
- When the timer reaches `00:00`, the examination is automatically submitted.

The timer is implemented using:

```java
javax.swing.Timer

👩‍💻 Author
Sakshi Karanjekar

GitHub: https://github.com/sakshikaranjekar9

LinkedIn: https://linkedin.com/in/sakshi-karanjekar


