-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 23, 2026 at 05:42 PM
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
-- Database: `horizoncampus_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `attendance`
--

CREATE TABLE `attendance` (
  `num` int(4) NOT NULL,
  `std_id` int(4) NOT NULL,
  `std_name` varchar(40) NOT NULL,
  `std_rn_num` int(4) NOT NULL,
  `semester` int(2) NOT NULL,
  `Module` int(2) NOT NULL,
  `date` date NOT NULL,
  `ab` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `attendance`
--

INSERT INTO `attendance` (`num`, `std_id`, `std_name`, `std_rn_num`, `semester`, `Module`, `date`, `ab`) VALUES
(1, 2, 'Shirmila Manohari Sirawira', 1969, 1, 1, '2025-06-11', 'Present ');

-- --------------------------------------------------------

--
-- Table structure for table `course`
--

CREATE TABLE `course` (
  `num` int(4) NOT NULL,
  `std_id` int(4) NOT NULL,
  `std_name` varchar(50) NOT NULL,
  `std_rn_num` int(4) NOT NULL,
  `faculty` varchar(40) NOT NULL,
  `degree` varchar(20) NOT NULL,
  `semester` int(2) NOT NULL,
  `Module1` varchar(40) NOT NULL,
  `Module2` varchar(40) NOT NULL,
  `Module3` varchar(40) NOT NULL,
  `Module4` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `course`
--

INSERT INTO `course` (`num`, `std_id`, `std_name`, `std_rn_num`, `faculty`, `degree`, `semester`, `Module1`, `Module2`, `Module3`, `Module4`) VALUES
(1, 2, 'Shirmila Manohari Sirawira', 1969, 'Information Technology', 'Advanced Diploma', 1, 'Software Engineering', 'Mathematics for Computing', 'Data Structures and Algorithms', 'Artificial Intelligence & Machine Learning'),
(2, 2, 'Shirmila Manohari Sirawira', 1969, 'Information Technology', 'Advanced Diploma', 2, 'Constitutional Law', 'Land Law', 'Financial Management', 'Accounting and costing');

-- --------------------------------------------------------

--
-- Table structure for table `marks`
--

CREATE TABLE `marks` (
  `fnum` int(4) NOT NULL,
  `std_id` int(2) NOT NULL,
  `std_name` varchar(40) NOT NULL,
  `rn_num` int(4) NOT NULL,
  `semester` int(2) NOT NULL,
  `mod1` varchar(100) NOT NULL,
  `mark1` double(5,2) NOT NULL,
  `grd1` varchar(20) DEFAULT NULL,
  `Mod2` varchar(100) NOT NULL,
  `mark2` double(5,2) NOT NULL,
  `grd2` varchar(20) DEFAULT NULL,
  `mod3` varchar(100) NOT NULL,
  `mark3` double(5,2) NOT NULL,
  `grd3` varchar(20) DEFAULT NULL,
  `mod4` varchar(100) NOT NULL,
  `mark4` double(5,2) NOT NULL,
  `grd4` varchar(20) DEFAULT NULL,
  `avg` double(5,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `marks`
--

INSERT INTO `marks` (`fnum`, `std_id`, `std_name`, `rn_num`, `semester`, `mod1`, `mark1`, `grd1`, `Mod2`, `mark2`, `grd2`, `mod3`, `mark3`, `grd3`, `mod4`, `mark4`, `grd4`, `avg`) VALUES
(1, 2, 'Shirmila Manohari Sirawira', 1969, 1, 'Software Engineering', 99.00, 'A', 'Mathematics for Computing', 59.00, 'B', 'Data Structures and Algorithms', 39.00, 'C', 'Artificial Intelligence & Machine Learning', 89.00, 'A', 3.25),
(2, 2, 'Shirmila Manohari Sirawira', 1969, 2, 'Constitutional Law', 90.00, 'A', 'Land Law', 100.00, 'A', 'Financial Management', 100.00, 'A', 'Accounting and costing', 100.00, 'A', 4.00);

-- --------------------------------------------------------

--
-- Table structure for table `student`
--

CREATE TABLE `student` (
  `std_ID` int(4) NOT NULL,
  `std_fname` varchar(50) NOT NULL,
  `rn_num` int(4) NOT NULL,
  `faculty` varchar(40) NOT NULL,
  `course` varchar(40) NOT NULL,
  `y_o_s` varchar(10) NOT NULL,
  `date_of_adm` date NOT NULL,
  `c_num` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `student`
--

INSERT INTO `student` (`std_ID`, `std_fname`, `rn_num`, `faculty`, `course`, `y_o_s`, `date_of_adm`, `c_num`) VALUES
(1, 'Akidu Dehan', 1968, 'Information Technology', 'Advanced Diploma', 'Male', '2025-06-10', 770101012),
(2, 'Shirmila Manohari Sirawira', 1969, 'Information Technology', 'Advanced Diploma', 'Female', '2025-06-10', 770101015);

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `id` int(11) NOT NULL,
  `s_email` varchar(50) NOT NULL,
  `S_uname` varchar(50) NOT NULL,
  `Role` varchar(50) NOT NULL,
  `s_pass` varchar(16) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `attendance`
--
ALTER TABLE `attendance`
  ADD PRIMARY KEY (`num`);

--
-- Indexes for table `course`
--
ALTER TABLE `course`
  ADD PRIMARY KEY (`num`);

--
-- Indexes for table `marks`
--
ALTER TABLE `marks`
  ADD PRIMARY KEY (`fnum`);

--
-- Indexes for table `student`
--
ALTER TABLE `student`
  ADD PRIMARY KEY (`std_ID`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `course`
--
ALTER TABLE `course`
  MODIFY `num` int(4) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=25;

--
-- AUTO_INCREMENT for table `marks`
--
ALTER TABLE `marks`
  MODIFY `fnum` int(4) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT for table `student`
--
ALTER TABLE `student`
  MODIFY `std_ID` int(4) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
