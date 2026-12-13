Online Train Reservation System

Project Overview

The Online Train Reservation System is a Java-based desktop application developed using Java Swing, JDBC and MySQL.

It allows customers to book train tickets, search booking details, cancel tickets and view booking history. Admins can manage trains, users and reservations.

Technologies Used

- Java (JDK 8)
- Java Swing (GUI)
- JDBC
- MySQL
- MySQL Connector/J
- jBCrypt (Password Hashing)

Main Features

Customer Module

- Customer Login
- Train Ticket Booking
- Automatic PNR Generation
- Search Booking by PNR
- Ticket Cancellation
- Booking History
- View Available Trains
- Search Trains by Route

Admin Module

- Admin Login
- Manage Trains (Add, Update, Delete)
- View All Bookings
- Manage Users
- Admin Reports
- Booking and Revenue Statistics

Project Setup

Requirements

- JDK 8 or later
- MySQL Server
- VS Code or any Java IDE

Database Configuration

1. Create a MySQL database named "train_reservation_db".
2. Set your MySQL password as a Windows environment variable named "DB_PASSWORD".
3. The default MySQL username is "root".
4. Add the required MySQL Connector/J and jBCrypt JAR files to the "lib" folder.

Compile the Project

Open the terminal in the project root folder and run:

$files = Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName.Substring($PWD.Path.Length + 1) }
javac -encoding UTF-8 -cp "out;lib/*" -d out $files

Run the Application

java -cp "out;lib/*" com.trainreservation.ui.LoginFrame

Project Purpose

This project was developed to understand Java desktop application development, database connectivity, CRUD operations, user authentication and transaction handling.

Author

Developed as part of the OIBSIP Java Development Internship.