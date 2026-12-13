GUESS MASTER – Number Guessing Game

OIBSIP Java Development Internship – Task 2

Project Overview

GUESS MASTER is a Java-based desktop number guessing game developed using Java Swing and MySQL.

The application allows users to register, log in, play number guessing games at different difficulty levels, and track their gaming performance.

Features

- User Registration and Login
- Secure Password Hashing
- Interactive Java Swing GUI
- Three Difficulty Levels: Easy, Medium and Hard
- Random Number Generation
- Too High / Too Low Hints
- Score Calculation System
- Game History
- Player Leaderboard
- Player Profile and Statistics
- MySQL Database Integration

Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- MySQL Connector/J
- Visual Studio Code

Project Structure

NUMBERGUESSINGGAME/
│
├── src/
│   ├── NumberGuessingGame.java
│   ├── NumberGuessingGameGUI.java
│   ├── LoginFrame.java
│   ├── RegisterFrame.java
│   ├── GameDashboardFrame.java
│   ├── AuthService.java
│   ├── ScoreService.java
│   ├── ScoreHistoryFrame.java
│   ├── LeaderboardFrame.java
│   ├── ProfileFrame.java
│   └── DBConnection.java
│
├── lib/
│   └── mysql-connector-j-26.1.0.jar
│
├── out/
├── data/
└── README.md

Database Setup

1. Install MySQL and open MySQL Workbench.
2. Create a database:

CREATE DATABASE guess_master;
USE guess_master;

3. Create the users and game_history tables using the SQL schema provided with the project.
4. Configure the database username and password in "DBConnection.java".
5. Add MySQL Connector/J to the project library.

How to Run

Open the project folder in VS Code.

Compile:

javac -cp "lib\*" -d out src\*.java

Run:

java -cp "out;lib\*" LoginFrame

How to Play

1. Register a new account.
2. Log in using your credentials.
3. Select Play Game from the dashboard.
4. Choose a difficulty level.
5. Guess the randomly generated number between 1 and 100.
6. Follow the hints and complete the game.
7. View your scores and gaming statistics.

Learning Outcomes

- Understanding Object-Oriented Programming in Java.
- Building desktop applications using Java Swing.
- Connecting Java applications with MySQL using JDBC.
- Implementing user authentication.
- Working with database operations.
- Developing interactive application features.

Internship

Organization: Oasis Infobyte (OIBSIP)
Domain: Java Development
Task: Task 2 – Number Guessing Game

Author

Developed as part of the OIBSIP Java Development Internship.