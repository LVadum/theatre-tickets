-- Виконайте після schema.sql від адміністратора MySQL.
-- Перед запуском замініть плейсхолдер на власний сильний пароль і задайте його в APP_DB_PASSWORD. Не надсилайте пароль у чат і не додавайте його до архіву.
CREATE USER IF NOT EXISTS 'theatre_app'@'localhost' IDENTIFIED BY 'SET_A_STRONG_PASSWORD_HERE';
GRANT SELECT, INSERT, UPDATE, DELETE ON theatre_tickets.* TO 'theatre_app'@'localhost';
FLUSH PRIVILEGES;

