CREATE DATABASE db_film;

USE db_film;

CREATE TABLE film (
    id INT AUTO_INCREMENT PRIMARY KEY,
    judul VARCHAR(100) NOT NULL,
    genre VARCHAR(50) NOT NULL,
    rating DOUBLE NOT NULL
);