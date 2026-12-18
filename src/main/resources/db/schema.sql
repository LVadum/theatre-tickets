CREATE DATABASE IF NOT EXISTS theatre_tickets CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE theatre_tickets;

CREATE TABLE IF NOT EXISTS app_user (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, full_name VARCHAR(120) NOT NULL,
  email VARCHAR(190) NOT NULL UNIQUE, password_hash VARCHAR(60) NOT NULL,
  role ENUM('ADMIN','CASHIER','VIEWER') NOT NULL DEFAULT 'VIEWER', created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS hall (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, name VARCHAR(100) NOT NULL UNIQUE,
  rows_count INT NOT NULL CHECK(rows_count BETWEEN 1 AND 40), seats_per_row INT NOT NULL CHECK(seats_per_row BETWEEN 1 AND 50)
);
CREATE TABLE IF NOT EXISTS seat (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, hall_id BIGINT NOT NULL, row_no INT NOT NULL, seat_no INT NOT NULL,
  UNIQUE(hall_id,row_no,seat_no), FOREIGN KEY(hall_id) REFERENCES hall(id) ON DELETE CASCADE
);
CREATE TABLE IF NOT EXISTS play (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, title VARCHAR(180) NOT NULL, author VARCHAR(150) NOT NULL,
  genre VARCHAR(80) NOT NULL, description TEXT, duration_minutes SMALLINT NOT NULL CHECK(duration_minutes BETWEEN 20 AND 360),
  age_limit TINYINT NOT NULL DEFAULT 0 CHECK(age_limit IN (0,6,12,16,18)), is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY uq_play_title_author(title,author)
);
CREATE TABLE IF NOT EXISTS showtime (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, play_id BIGINT NOT NULL, hall_id BIGINT NOT NULL,
  starts_at DATETIME NOT NULL, base_price DECIMAL(9,2) NOT NULL CHECK(base_price >= 0), status ENUM('SCHEDULED','CANCELLED') NOT NULL DEFAULT 'SCHEDULED',
  FOREIGN KEY(play_id) REFERENCES play(id), FOREIGN KEY(hall_id) REFERENCES hall(id),
  INDEX ix_showtime_starts(starts_at), INDEX ix_showtime_play(play_id)
);
CREATE TABLE IF NOT EXISTS ticket (
  id BIGINT PRIMARY KEY AUTO_INCREMENT, showtime_id BIGINT NOT NULL, seat_id BIGINT NOT NULL, buyer_id BIGINT NOT NULL,
  price DECIMAL(9,2) NOT NULL CHECK(price >= 0), status ENUM('RESERVED','PAID','CANCELLED') NOT NULL DEFAULT 'RESERVED',
  booked_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY(showtime_id) REFERENCES showtime(id), FOREIGN KEY(seat_id) REFERENCES seat(id), FOREIGN KEY(buyer_id) REFERENCES app_user(id),
  UNIQUE(showtime_id,seat_id), INDEX ix_ticket_buyer(buyer_id), INDEX ix_ticket_status(status)
);

CREATE OR REPLACE VIEW show_occupancy AS
SELECT st.id AS showtime_id, p.title, st.starts_at, h.name AS hall_name,
       COUNT(DISTINCT s.id) AS capacity,
       COUNT(DISTINCT CASE WHEN t.status IN ('RESERVED','PAID') THEN t.id END) AS occupied,
       ROUND(100.0 * COUNT(DISTINCT CASE WHEN t.status IN ('RESERVED','PAID') THEN t.id END) / NULLIF(COUNT(DISTINCT s.id),0), 1) AS occupancy_pct
FROM showtime st JOIN play p ON p.id=st.play_id JOIN hall h ON h.id=st.hall_id
JOIN seat s ON s.hall_id=h.id LEFT JOIN ticket t ON t.showtime_id=st.id AND t.seat_id=s.id
GROUP BY st.id,p.title,st.starts_at,h.name;

INSERT INTO hall(name,rows_count,seats_per_row) VALUES ('Велика зала',8,12) ON DUPLICATE KEY UPDATE name=VALUES(name);
INSERT INTO seat(hall_id,row_no,seat_no)
SELECT h.id,r.n,s.n FROM hall h
JOIN (SELECT 1 n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8) r ON r.n<=h.rows_count
JOIN (SELECT 1 n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION SELECT 10 UNION SELECT 11 UNION SELECT 12) s ON s.n<=h.seats_per_row
WHERE h.name='Велика зала' ON DUPLICATE KEY UPDATE seat_no=VALUES(seat_no);

INSERT INTO play(title,author,genre,description,duration_minutes,age_limit) VALUES
('Лісова пісня','Леся Українка','Драма','Мавка та Лукаш зустрічаються у світі, де людське й міфічне переплітаються.',120,12),
('Наталка Полтавка','Іван Котляревський','Музична вистава','Класична історія кохання, вірності та вибору.',105,6),
('За двома зайцями','Михайло Старицький','Комедія','Комедія про гонитву за вигодою та справжні почуття.',115,12)
ON DUPLICATE KEY UPDATE description=VALUES(description);

INSERT INTO showtime(play_id,hall_id,starts_at,base_price)
SELECT p.id,h.id,TIMESTAMP(DATE_ADD(CURRENT_DATE, INTERVAL d.day DAY),'19:00:00'),450.00
FROM play p JOIN hall h ON h.name='Велика зала'
JOIN (SELECT 1 day UNION SELECT 2 UNION SELECT 3) d
WHERE NOT EXISTS (SELECT 1 FROM showtime st WHERE st.play_id=p.id AND DATE(st.starts_at)=DATE_ADD(CURRENT_DATE,INTERVAL d.day DAY));

-- DEMO USERS: demo123 (BCrypt hashes, change after first deployment)
INSERT INTO app_user(full_name,email,password_hash,role) VALUES
('Адміністратор','admin@theatre.local','$2a$10$EQ/ZyHZ6EPIuLgyCsp62SuBOcUZBdnHbhankj86UlwxaG70PYphJa','ADMIN'),
('Касир','cashier@theatre.local','$2a$10$EQ/ZyHZ6EPIuLgyCsp62SuBOcUZBdnHbhankj86UlwxaG70PYphJa','CASHIER')
ON DUPLICATE KEY UPDATE email=VALUES(email);
