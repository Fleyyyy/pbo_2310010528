-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 12 Nov 2025 pada 10.40
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010528`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `detailpendapatan`
--

CREATE TABLE `detailpendapatan` (
  `kode_detail` varchar(11) NOT NULL,
  `kode_pendapatan` varchar(11) NOT NULL,
  `nama_pendapatan` varchar(100) NOT NULL,
  `nominal` varchar(50) NOT NULL,
  `tanggal` varchar(50) NOT NULL,
  `jenis_pendapatan` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `detailpengeluaran`
--

CREATE TABLE `detailpengeluaran` (
  `kode_detail2` varchar(11) NOT NULL,
  `kode_pengeluaran` varchar(11) NOT NULL,
  `nama_pengeluaran` varchar(100) NOT NULL,
  `nominal` varchar(50) NOT NULL,
  `tanggal` varchar(50) NOT NULL,
  `jenis_pengeluaran` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `pendapatan`
--

CREATE TABLE `pendapatan` (
  `kode_detail` varchar(11) NOT NULL,
  `kd_pendapatan` varchar(11) NOT NULL,
  `tanggal_pendapatan` varchar(50) NOT NULL,
  `jumlah_pendapatan` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `pengeluaran`
--

CREATE TABLE `pengeluaran` (
  `kode_detail2` varchar(11) NOT NULL,
  `kd_pengeluaran` varchar(11) NOT NULL,
  `tanggal_pengeluaran` varchar(50) NOT NULL,
  `jumlah_pengeluaran` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `detailpendapatan`
--
ALTER TABLE `detailpendapatan`
  ADD PRIMARY KEY (`kode_detail`);

--
-- Indeks untuk tabel `detailpengeluaran`
--
ALTER TABLE `detailpengeluaran`
  ADD PRIMARY KEY (`kode_detail2`);

--
-- Indeks untuk tabel `pendapatan`
--
ALTER TABLE `pendapatan`
  ADD PRIMARY KEY (`kode_detail`);

--
-- Indeks untuk tabel `pengeluaran`
--
ALTER TABLE `pengeluaran`
  ADD PRIMARY KEY (`kode_detail2`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
