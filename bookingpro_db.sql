-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 10, 2026 at 10:04 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bookingpro_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `bookings`
--

CREATE TABLE `bookings` (
  `booking_id` int(11) NOT NULL,
  `customer_id` int(11) NOT NULL,
  `room_id` int(11) NOT NULL,
  `check_in_date` date NOT NULL,
  `check_out_date` date NOT NULL,
  `guest_count` int(11) NOT NULL DEFAULT 1,
  `total_amount` decimal(12,2) NOT NULL DEFAULT 0.00,
  `status` enum('PENDING','CONFIRMED','CHECKED_IN','CHECKED_OUT','CANCELLED') NOT NULL DEFAULT 'PENDING',
  `special_request` varchar(500) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ;

--
-- Dumping data for table `bookings`
--

INSERT INTO `bookings` (`booking_id`, `customer_id`, `room_id`, `check_in_date`, `check_out_date`, `guest_count`, `total_amount`, `status`, `special_request`, `created_at`, `updated_at`) VALUES
(1, 1, 2, '2026-07-09', '2026-07-12', 2, 36000.00, 'CHECKED_IN', 'Extra pillows requested', '2026-07-07 09:12:47', '2026-07-10 09:12:47'),
(2, 2, 5, '2026-07-08', '2026-07-11', 3, 96000.00, 'CHECKED_IN', 'Airport pickup requested', '2026-07-05 09:12:47', '2026-07-10 09:12:47'),
(3, 3, 4, '2026-07-11', '2026-07-14', 2, 57000.00, 'CONFIRMED', 'Late check-in requested', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(4, 4, 1, '2026-07-10', '2026-07-12', 1, 24000.00, 'PENDING', NULL, '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(5, 5, 3, '2026-07-13', '2026-07-15', 2, 37000.00, 'CONFIRMED', 'Quiet room preferred', '2026-07-09 09:12:47', '2026-07-10 09:12:47'),
(6, 6, 7, '2026-07-03', '2026-07-06', 4, 78000.00, 'CHECKED_OUT', NULL, '2026-06-30 09:12:47', '2026-07-10 09:12:47'),
(7, 7, 1, '2026-07-16', '2026-07-18', 2, 24000.00, 'CANCELLED', 'Cancelled by customer', '2026-07-08 09:12:47', '2026-07-10 09:12:47');

-- --------------------------------------------------------

--
-- Table structure for table `customers`
--

CREATE TABLE `customers` (
  `customer_id` int(11) NOT NULL,
  `full_name` varchar(120) NOT NULL,
  `nic_passport` varchar(50) DEFAULT NULL,
  `phone` varchar(30) DEFAULT NULL,
  `email` varchar(120) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `customers`
--

INSERT INTO `customers` (`customer_id`, `full_name`, `nic_passport`, `phone`, `email`, `address`, `created_at`) VALUES
(1, 'Nimal Perera', '199012345678', '0771234567', 'nimal.perera@email.com', 'Colombo', '2026-07-10 09:12:47'),
(2, 'Amaya Silva', '199512345679', '0712345678', 'amaya.silva@email.com', 'Kandy', '2026-07-10 09:12:47'),
(3, 'Kasun Fernando', '199212345680', '0763456789', 'kasun.fernando@email.com', 'Galle', '2026-07-10 09:12:47'),
(4, 'Dinithi Jayasinghe', '199812345681', '0754567890', 'dinithi.j@email.com', 'Negombo', '2026-07-10 09:12:47'),
(5, 'Sahan Bandara', '199412345682', '0725678901', 'sahan.bandara@email.com', 'Kurunegala', '2026-07-10 09:12:47'),
(6, 'Tharushi Dias', '200012345683', '0786789012', 'tharushi.dias@email.com', 'Matara', '2026-07-10 09:12:47'),
(7, 'Chamod Wijesinghe', '199612345684', '0707890123', 'chamod.w@email.com', 'Anuradhapura', '2026-07-10 09:12:47'),
(8, 'Vidura Ushan', '20309810245', '0764511613', 'ushanp02@gmail.com', 'Piliyandala', '2026-07-10 09:19:24');

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
  `payment_id` int(11) NOT NULL,
  `booking_id` int(11) NOT NULL,
  `amount` decimal(12,2) NOT NULL,
  `payment_date` date NOT NULL,
  `payment_method` enum('CASH','CARD','BANK_TRANSFER','ONLINE') NOT NULL,
  `payment_status` enum('PAID','PENDING','REFUNDED') NOT NULL DEFAULT 'PAID',
  `reference_number` varchar(100) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`payment_id`, `booking_id`, `amount`, `payment_date`, `payment_method`, `payment_status`, `reference_number`, `created_at`) VALUES
(1, 1, 36000.00, '2026-07-09', 'CARD', 'PAID', 'PAY-001', '2026-07-10 09:12:47'),
(2, 2, 96000.00, '2026-07-08', 'BANK_TRANSFER', 'PAID', 'PAY-002', '2026-07-10 09:12:47'),
(3, 3, 20000.00, '2026-07-10', 'ONLINE', 'PAID', 'PAY-003', '2026-07-10 09:12:47'),
(4, 4, 12000.00, '2026-07-10', 'CASH', 'PENDING', 'PAY-004', '2026-07-10 09:12:47'),
(5, 5, 18500.00, '2026-07-09', 'CARD', 'PAID', 'PAY-005', '2026-07-10 09:12:47'),
(6, 6, 78000.00, '2026-07-03', 'CASH', 'PAID', 'PAY-006', '2026-07-10 09:12:47'),
(7, 7, 6000.00, '2026-07-08', 'ONLINE', 'REFUNDED', 'PAY-007', '2026-07-10 09:12:47');

-- --------------------------------------------------------

--
-- Table structure for table `rooms`
--

CREATE TABLE `rooms` (
  `room_id` int(11) NOT NULL,
  `room_number` varchar(20) NOT NULL,
  `room_type_id` int(11) NOT NULL,
  `floor_number` int(11) NOT NULL DEFAULT 0,
  `capacity` int(11) NOT NULL,
  `price_per_night` decimal(12,2) NOT NULL,
  `status` enum('AVAILABLE','OCCUPIED','RESERVED','MAINTENANCE','INACTIVE') NOT NULL DEFAULT 'AVAILABLE',
  `description` varchar(500) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `rooms`
--

INSERT INTO `rooms` (`room_id`, `room_number`, `room_type_id`, `floor_number`, `capacity`, `price_per_night`, `status`, `description`, `created_at`, `updated_at`) VALUES
(1, '101', 1, 1, 2, 12000.00, 'AVAILABLE', 'Standard room on the first floor', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(2, '102', 1, 1, 2, 12000.00, 'OCCUPIED', 'Standard room close to reception', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(3, '201', 2, 2, 2, 18500.00, 'AVAILABLE', 'Deluxe room with balcony', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(4, '202', 2, 2, 2, 19000.00, 'RESERVED', 'Deluxe room with city view', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(5, '301', 3, 3, 4, 32000.00, 'OCCUPIED', 'Suite with separate living area', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(6, '302', 3, 3, 4, 34000.00, 'MAINTENANCE', 'Premium suite currently under maintenance', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(7, '401', 4, 4, 5, 26000.00, 'AVAILABLE', 'Family room with extra sleeping space', '2026-07-10 09:12:47', '2026-07-10 09:12:47'),
(8, '407', 2, 1, 2, 40000.00, 'AVAILABLE', 'new room', '2026-07-10 19:03:33', '2026-07-10 19:03:33');

-- --------------------------------------------------------

--
-- Table structure for table `room_types`
--

CREATE TABLE `room_types` (
  `room_type_id` int(11) NOT NULL,
  `type_name` varchar(80) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `default_capacity` int(11) NOT NULL DEFAULT 1,
  `base_price` decimal(12,2) NOT NULL DEFAULT 0.00,
  `is_active` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `room_types`
--

INSERT INTO `room_types` (`room_type_id`, `type_name`, `description`, `default_capacity`, `base_price`, `is_active`) VALUES
(1, 'Standard', 'Standard guest room', 2, 0.00, 1),
(2, 'Deluxe', 'Deluxe guest room', 2, 0.00, 1),
(3, 'Suite', 'Suite room', 4, 0.00, 1),
(4, 'Family', 'Family room', 5, 0.00, 1);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `full_name` varchar(120) NOT NULL,
  `username` varchar(60) NOT NULL,
  `password_hash` char(64) NOT NULL,
  `role` enum('ADMIN','STAFF') NOT NULL DEFAULT 'STAFF',
  `is_active` tinyint(1) NOT NULL DEFAULT 1,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `username`, `password_hash`, `role`, `is_active`, `created_at`) VALUES
(1, 'BookingPro Administrator', 'admin', 'e86f78a8a3caf0b60d8e74e5942aa6d86dc150cd3c03338aef25b7d2d7e3acc7', 'ADMIN', 1, '2026-07-10 08:27:42'),
(2, 'Front Desk Staff', 'frontdesk', '61cb195b78baa109f48faf12a917b0f2c09cebb9ed3b47f977c6d4b64b722f7a', 'STAFF', 1, '2026-07-10 09:12:47'),
(3, 'Accounts Staff', 'accounts', '934975bf2a884e397d6e3f50ded9d96221b82ec6af04565a5917ff74b8347c2c', 'STAFF', 1, '2026-07-10 09:12:47'),
(4, 'Hotel Manager', 'manager', 'e8392925a98c9c22795d1fc5d0dfee5b9a6943f6b768ec5a2a0c077e5ed119cf', 'ADMIN', 1, '2026-07-10 09:12:47'),
(5, 'Vidura Ushan', 'Vidura', 'e6864f446705d05d5420ae54fafad88f405b3f4cb2b0bef5222cbeacf663a4a1', 'STAFF', 1, '2026-07-10 13:01:56');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bookings`
--
ALTER TABLE `bookings`
  ADD PRIMARY KEY (`booking_id`),
  ADD KEY `fk_bookings_customer` (`customer_id`),
  ADD KEY `fk_bookings_room` (`room_id`),
  ADD KEY `idx_bookings_dates` (`check_in_date`,`check_out_date`),
  ADD KEY `idx_bookings_status` (`status`);

--
-- Indexes for table `customers`
--
ALTER TABLE `customers`
  ADD PRIMARY KEY (`customer_id`),
  ADD UNIQUE KEY `nic_passport` (`nic_passport`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`payment_id`),
  ADD KEY `fk_payments_booking` (`booking_id`),
  ADD KEY `idx_payments_status` (`payment_status`);

--
-- Indexes for table `rooms`
--
ALTER TABLE `rooms`
  ADD PRIMARY KEY (`room_id`),
  ADD UNIQUE KEY `room_number` (`room_number`),
  ADD KEY `fk_rooms_room_type` (`room_type_id`),
  ADD KEY `idx_rooms_status` (`status`);

--
-- Indexes for table `room_types`
--
ALTER TABLE `room_types`
  ADD PRIMARY KEY (`room_type_id`),
  ADD UNIQUE KEY `type_name` (`type_name`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bookings`
--
ALTER TABLE `bookings`
  MODIFY `booking_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `customers`
--
ALTER TABLE `customers`
  MODIFY `customer_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
  MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `rooms`
--
ALTER TABLE `rooms`
  MODIFY `room_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `room_types`
--
ALTER TABLE `room_types`
  MODIFY `room_type_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bookings`
--
ALTER TABLE `bookings`
  ADD CONSTRAINT `fk_bookings_customer` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`customer_id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_bookings_room` FOREIGN KEY (`room_id`) REFERENCES `rooms` (`room_id`) ON UPDATE CASCADE;

--
-- Constraints for table `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `fk_payments_booking` FOREIGN KEY (`booking_id`) REFERENCES `bookings` (`booking_id`) ON UPDATE CASCADE;

--
-- Constraints for table `rooms`
--
ALTER TABLE `rooms`
  ADD CONSTRAINT `fk_rooms_room_type` FOREIGN KEY (`room_type_id`) REFERENCES `room_types` (`room_type_id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
