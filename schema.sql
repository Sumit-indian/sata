-- ============================================
-- Hotel Management System - Database Schema
-- DBMS Lab Experiment No. 11
-- ============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS hotel_management;
USE hotel_management;

-- Step 2: Create tables

-- Rooms table
CREATE TABLE IF NOT EXISTS rooms (
    room_id     INT PRIMARY KEY AUTO_INCREMENT,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    room_type   ENUM('Single', 'Double', 'Suite', 'Deluxe') NOT NULL,
    price       DECIMAL(10,2) NOT NULL,
    status      ENUM('Available', 'Booked') DEFAULT 'Available'
);

-- Guests table
CREATE TABLE IF NOT EXISTS guests (
    guest_id    INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    phone       VARCHAR(15) NOT NULL,
    email       VARCHAR(100),
    address     VARCHAR(255)
);

-- Bookings table
CREATE TABLE IF NOT EXISTS bookings (
    booking_id   INT PRIMARY KEY AUTO_INCREMENT,
    guest_id     INT NOT NULL,
    room_id      INT NOT NULL,
    check_in     DATE NOT NULL,
    check_out    DATE,
    total_amount DECIMAL(10,2),
    FOREIGN KEY (guest_id) REFERENCES guests(guest_id),
    FOREIGN KEY (room_id)  REFERENCES rooms(room_id)
);

-- Step 3: Insert sample data

INSERT INTO rooms (room_number, room_type, price, status) VALUES
('101', 'Single', 1500.00, 'Available'),
('102', 'Double', 2500.00, 'Available'),
('103', 'Suite',  5000.00, 'Available'),
('104', 'Deluxe', 7500.00, 'Available'),
('201', 'Single', 1500.00, 'Available'),
('202', 'Double', 2500.00, 'Booked');

INSERT INTO guests (name, phone, email, address) VALUES
('Rahul Sharma',  '9876543210', 'rahul@email.com',  'Mumbai'),
('Priya Patel',   '9876543211', 'priya@email.com',  'Pune'),
('Amit Kumar',    '9876543212', 'amit@email.com',    'Delhi');

INSERT INTO bookings (guest_id, room_id, check_in, check_out, total_amount) VALUES
(2, 6, '2026-04-08', '2026-04-10', 5000.00);
