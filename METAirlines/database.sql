CREATE DATABASE IF NOT EXISTS met_airlines;
USE met_airlines;

CREATE TABLE IF NOT EXISTS user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS flight (
    id INT PRIMARY KEY AUTO_INCREMENT,
    flight_number VARCHAR(20) NOT NULL,
    `from` VARCHAR(100) NOT NULL,
    `to` VARCHAR(100) NOT NULL,
    date DATE NOT NULL,
    flight_time TIME NOT NULL,
    price DOUBLE NOT NULL
);

CREATE TABLE IF NOT EXISTS booking (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    flight_id INT NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
    FOREIGN KEY (flight_id) REFERENCES flight(id) ON DELETE CASCADE
);

-- Sample Flights
INSERT INTO flight (flight_number, `from`, `to`, date, flight_time, price) VALUES
('MA101', 'Mumbai', 'Delhi', '2026-12-25', '08:30:00', 4500.00),
('MA102', 'Mumbai', 'Delhi', '2026-12-25', '14:15:00', 5200.00),
('MA201', 'Delhi', 'Bangalore', '2026-12-26', '10:00:00', 6100.00),
('MA305', 'Mumbai', 'Pune', '2026-12-25', '19:45:00', 2500.00);
