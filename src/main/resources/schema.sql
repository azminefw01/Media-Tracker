CREATE DATABASE IF NOT EXISTS media_tracker;
USE media_tracker;

DROP table IF EXISTS user_medias;
DROP TABLE IF EXISTS medias;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(100) UNIQUE NOT NULL,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
                           ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE medias (
                        media_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        title VARCHAR(255) NOT NULL,
                        media_type ENUM('MOVIE' , 'GAME' , 'ANIME' , 'SERIES' , 'BOOK' , 'COMICS') NOT NULL,
                        inserted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                        UNIQUE (title, media_type)
);

CREATE TABLE user_medias (
                             user_media_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             user_id BIGINT NOT NULL,
                             media_id BIGINT NOT NULL,
                             media_status ENUM('TODO' , 'IN_PROGRESS' , 'PAUSED' , 'DROPPED' , 'COMPLETED' , 'BACKLOG') NOT NULL DEFAULT 'TODO',
                             added_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                             completed_at TIMESTAMP DEFAULT NULL,

                             FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
                             FOREIGN KEY (media_id) REFERENCES medias(media_id) ON DELETE CASCADE,

                             UNIQUE(user_id, media_id)
);

SHOW TABLES;
