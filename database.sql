CREATE DATABASE railway_system;
USE railway_system;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50)
);

CREATE TABLE trains (
    train_id INT AUTO_INCREMENT PRIMARY KEY,
    train_name VARCHAR(100),
    source VARCHAR(50),
    destination VARCHAR(50),
    seats INT
);

CREATE TABLE bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    train_id INT,
    seats_booked INT
);

INSERT INTO trains(train_name, source, destination, seats)
VALUES 
('Express 1','Bangalore','Chennai',100),
('Express 2','Delhi','Mumbai',120);
