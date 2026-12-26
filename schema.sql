CREATE DATABASE IF NOT EXISTS teamaker_db;
USE teamaker_db;

CREATE TABLE IF NOT EXISTS consumption_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cups INT NOT NULL,
    log_date DATE NOT NULL
);
