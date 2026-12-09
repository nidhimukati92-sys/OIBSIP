-- ================================================================
--  Online Train Reservation System
--  File    : database_setup.sql
--  Purpose : Create the database, all tables, and insert sample data
--
--  HOW TO RUN
--  ----------
--  Option A - MySQL Workbench
--    1. Open MySQL Workbench and connect to your local server.
--    2. File -> Open SQL Script -> select this file.
--    3. Press Ctrl+Shift+Enter  (Execute All Statements).
--
--  Option B - MySQL Command-Line
--    mysql -u root -p < docs/database_setup.sql
--
--  Run this script ONCE before starting the Java application.
-- ================================================================


-- ----------------------------------------------------------------
-- STEP 1 : Database
-- ----------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS train_reservation_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE train_reservation_db;


-- ----------------------------------------------------------------
-- STEP 2 : USERS table
--          Stores both ADMIN and CUSTOMER accounts.
-- ----------------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    user_id    INT          NOT NULL AUTO_INCREMENT,
    username   VARCHAR(50)  NOT NULL,
    password   VARCHAR(255) NOT NULL,
    full_name  VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL,
    phone      VARCHAR(15)  DEFAULT NULL,
    role       ENUM('ADMIN','CUSTOMER') NOT NULL DEFAULT 'CUSTOMER',
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (user_id),
    CONSTRAINT uq_username UNIQUE (username),
    CONSTRAINT uq_email    UNIQUE (email)
);


-- ----------------------------------------------------------------
-- STEP 3 : TRAINS table
--          Holds schedule, capacity, and fare for every train.
-- ----------------------------------------------------------------
CREATE TABLE IF NOT EXISTS trains (
    train_id        INT           NOT NULL AUTO_INCREMENT,
    train_number    VARCHAR(20)   NOT NULL,
    train_name      VARCHAR(100)  NOT NULL,
    source          VARCHAR(100)  NOT NULL,
    destination     VARCHAR(100)  NOT NULL,
    departure_time  TIME          NOT NULL,
    arrival_time    TIME          NOT NULL,
    total_seats     INT           NOT NULL DEFAULT 100,
    available_seats INT           NOT NULL DEFAULT 100,
    fare_per_seat   DECIMAL(10,2) NOT NULL,
    created_at      TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (train_id),
    CONSTRAINT uq_train_number UNIQUE (train_number)
);


-- ----------------------------------------------------------------
-- STEP 4 : BOOKINGS table
--          Each row is one reservation by a user for a train.
-- ----------------------------------------------------------------
CREATE TABLE IF NOT EXISTS bookings (
    booking_id      INT           NOT NULL AUTO_INCREMENT,
    user_id         INT           NOT NULL,
    train_id        INT           NOT NULL,
    number_of_seats INT           NOT NULL DEFAULT 1,
    total_fare      DECIMAL(10,2) NOT NULL,
    journey_date    DATE          NOT NULL,
    booking_date    TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status          ENUM('CONFIRMED','CANCELLED','PENDING') NOT NULL DEFAULT 'CONFIRMED',

    PRIMARY KEY (booking_id),
    CONSTRAINT fk_booking_user  FOREIGN KEY (user_id)
        REFERENCES users(user_id)   ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_booking_train FOREIGN KEY (train_id)
        REFERENCES trains(train_id) ON DELETE CASCADE ON UPDATE CASCADE
);


-- ----------------------------------------------------------------
-- STEP 5 : PASSENGERS table
--          Individual passenger details linked to a booking.
--          One booking can have multiple passengers.
-- ----------------------------------------------------------------
CREATE TABLE IF NOT EXISTS passengers (
    passenger_id INT          NOT NULL AUTO_INCREMENT,
    booking_id   INT          NOT NULL,
    name         VARCHAR(100) NOT NULL,
    age          INT          NOT NULL,
    gender       ENUM('Male','Female','Other') NOT NULL,
    seat_number  VARCHAR(10)  DEFAULT NULL,

    PRIMARY KEY (passenger_id),
    CONSTRAINT fk_passenger_booking FOREIGN KEY (booking_id)
        REFERENCES bookings(booking_id) ON DELETE CASCADE ON UPDATE CASCADE
);


-- ----------------------------------------------------------------
-- STEP 6 : Sample Data - Admin account
--
--  Username : admin
--  Password : admin123  (plain text for initial setup only)
--
--  IMPORTANT: Once you implement password hashing in UserDAO.java,
--  update this row with the real hash value.
-- ----------------------------------------------------------------
INSERT INTO users (username, password, full_name, email, phone, role)
VALUES ('admin', 'admin123', 'System Administrator', 'admin@trainreservation.com', '9999999999', 'ADMIN');


-- ----------------------------------------------------------------
-- STEP 7 : Sample Data - Trains
-- ----------------------------------------------------------------
INSERT INTO trains
    (train_number, train_name, source, destination,
     departure_time, arrival_time, total_seats, available_seats, fare_per_seat)
VALUES
    ('12301', 'Rajdhani Express',  'New Delhi', 'Mumbai',    '16:55:00', '08:35:00', 500, 500,  850.00),
    ('12002', 'Shatabdi Express',  'Chennai',   'Bangalore', '06:00:00', '11:00:00', 300, 300,  450.00),
    ('12259', 'Duronto Express',   'Kolkata',   'New Delhi', '20:05:00', '10:40:00', 400, 400,  950.00),
    ('11077', 'Jhelum Express',    'Pune',      'Jammu',     '12:35:00', '06:50:00', 350, 350,  700.00),
    ('22691', 'Karnataka Express', 'Bangalore', 'New Delhi', '20:00:00', '10:20:00', 450, 450, 1050.00);


-- ----------------------------------------------------------------
-- STEP 8 : Verify - list all created tables
-- ----------------------------------------------------------------
SHOW TABLES;