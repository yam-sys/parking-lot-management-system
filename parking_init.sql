DROP DATABASE IF EXISTS parking_system;
CREATE DATABASE parking_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE parking_system;

-- 管理员表
CREATE TABLE admins (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

INSERT INTO admins (username, password) VALUES ('admin', 'admin123');

-- 用户表
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    card_type VARCHAR(20) NOT NULL, -- 'TIMES' (次卡) or 'MONTHLY' (月卡)
    register_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 车辆表
CREATE TABLE vehicles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    license_plate VARCHAR(20) NOT NULL,
    remaining_times INT DEFAULT 0, -- 次卡余额
    expiry_date DATE, -- 月卡到期日
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 收入/交易记录表
CREATE TABLE income_records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    license_plate VARCHAR(20),
    amount DECIMAL(10, 2),
    transaction_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    type VARCHAR(20), -- 'RECHARGE' (充值), 'REFUND' (退费)
    category VARCHAR(20), -- 'TIMES', 'MONTHLY'
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
