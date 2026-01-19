# Bicycle Rental System

A robust, multi-threaded Java Client-Server application for managing bicycle rentals, developed as a final project for the **Software Design** course at the University of Belgrade, Faculty of Organizational Sciences (FON).

## 🚀 Overview
The system is designed using a **3-tier architecture** to manage bike inventories, clients, and rental transactions. It implements advanced software engineering principles including the **Repository pattern**, **System Operations (SO)**, and a custom **MVC** on the client side.

## 🛠 Tech Stack
- **Language:** Java SE
- **Architecture:** Client-Server (Socket communication)
- **Database:** MySQL (MariaDB via XAMPP)
- **Design Patterns:** Singleton, Controller, Repository, Command/System Operation.
- **GUI:** Java Swing

## 🏗 System Architecture
The project is divided into three main components:
1. **Common:** Shared domain objects (Bicycle, Client, Rental) and communication constants.
2. **Server:** Multi-threaded server that handles concurrent client requests, manages database transactions, and executes system operations.
3. **Client:** Swing-based desktop application implementing the Controller pattern to manage UI logic and server communication.

## 📋 Features
- **Client Management:** Create and search clients.
- **Bicycle Inventory:** Manage bike data and availability.
- **Rental Processing:** Track active rentals, returns, and history.
- **Multi-threading:** Server supports multiple simultaneous client connections using Java Threads.

## 🚦 Installation & Setup

### 1. Database Setup
1. Open **XAMPP Control Panel** and start **Apache** and **MySQL**.
2. Open your SQL tool (e.g., SQLYog) and create a database named `bicycle_rental`.
3. Import the database script from `/resources/database.sql`.

### 2. Project Configuration
1. Open all three projects (`Common`, `Server`, `Client`) in **NetBeans**.
2. Perform **Clean and Build** on the **Common** project first.
3. In Server/Client properties, ensure `Common.jar` and `mysql-connector` are correctly referenced in Libraries (relative paths).

### 3. Running the App
1. Run the **Server** project first (it will start listening on the default port).
2. Run one or more instances of the **Client** project.

## 📄 Documentation
Detailed technical documentation (UML diagrams, design decisions, and testing) can be found in the `/docs` folder.