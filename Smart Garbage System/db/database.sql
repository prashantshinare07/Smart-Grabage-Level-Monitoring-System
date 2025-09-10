CREATE DATABASE smart_garbage;

USE smart_garbage;

CREATE TABLE logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    log_message VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
