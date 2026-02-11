# 🏨 Smart Hostel IoT Monitoring System

> A Java-based IoT backend simulation that monitors multiple hostel rooms using virtual sensors, smart automation logic, and real-time decision making.

---

## 📌 Project Overview

The **Smart Hostel IoT Monitoring System** simulates an IoT-enabled hostel infrastructure where environmental data from different rooms is continuously monitored and analyzed.

This project demonstrates how IoT systems collect sensor data, process it, trigger automated actions, and generate alerts — all implemented using core Java and Object-Oriented Programming principles.

---

## 🧠 System Architecture

Virtual Sensors → Data Processing → Smart Decision Engine → Alert System → Logging Module

Each room acts as a node in the IoT network and maintains its own data history.

---

## 🚀 Features

### 🌡 Environmental Monitoring
- Real-time temperature simulation
- Humidity tracking
- Gas leak detection (random anomaly simulation)

### 💡 Smart Automation
- Automatic fan activation when temperature exceeds threshold
- High temperature warnings
- Emergency gas leak alerts

### 🏨 Multi-Room Management
- Supports multiple hostel rooms
- Independent monitoring per room
- Scalable structure for expansion

### 📊 Data Analytics
- Temperature history tracking
- Average temperature calculation per room

### 💾 Logging System
- Saves room statistics to external file (`room_logs.txt`)
- Demonstrates Java file handling

---

## 🛠 Technologies Used

- Java (Core)
- Object-Oriented Programming
- ArrayList Data Structures
- File Handling (FileWriter)
- Console-based UI

---

## 📂 Project Structure

SmartHostel-IoT-Monitoring-System/
│
├── Sensor.java # Simulates IoT sensors
├── Room.java # Room entity with smart logic
├── Main.java # System controller & menu
├── room_logs.txt # Generated log file
└── README.md
