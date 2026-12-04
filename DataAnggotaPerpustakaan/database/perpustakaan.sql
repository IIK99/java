-- Database: db_perpustakaan
-- Studi Kasus: Data Anggota Perpustakaan (Tugas Individu Java II - UNPAM)

CREATE DATABASE IF NOT EXISTS db_perpustakaan;
USE db_perpustakaan;

-- Tabel Users untuk Login & Session
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'Petugas'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO users (username, password, nama_lengkap, role) VALUES
('admin', 'admin123', 'Administrator Perpustakaan', 'Admin'),
('petugas', 'petugas123', 'Petugas Layanan Sirkulasi', 'Petugas');

-- Tabel Anggota Perpustakaan
DROP TABLE IF EXISTS anggota;
CREATE TABLE anggota (
    id_anggota VARCHAR(15) PRIMARY KEY,
    nama_anggota VARCHAR(100) NOT NULL,
    jenis_kelamin ENUM('Laki-laki', 'Perempuan') NOT NULL,
    tempat_lahir VARCHAR(50) NOT NULL,
    tanggal_lahir DATE NOT NULL,
    no_telepon VARCHAR(15) NOT NULL,
    email VARCHAR(100) NULL,
    alamat TEXT NOT NULL,
    tanggal_daftar DATE NOT NULL,
    status_anggota ENUM('Aktif', 'Non-Aktif') NOT NULL DEFAULT 'Aktif'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO anggota (id_anggota, nama_anggota, jenis_kelamin, tempat_lahir, tanggal_lahir, no_telepon, email, alamat, tanggal_daftar, status_anggota) VALUES
('AGT001', 'Ahmad Fauzi', 'Laki-laki', 'Tangerang', '2002-04-15', '081234567890', 'ahmad.fauzi@email.com', 'Jl. Surya Kencana No. 12, Pamulang, Tangerang Selatan', '2026-01-10', 'Aktif'),
('AGT002', 'Siti Nurhaliza', 'Perempuan', 'Jakarta', '2003-08-22', '082198765432', 'siti.nur@email.com', 'Jl. Pajajaran No. 45, Ciputat, Tangerang Selatan', '2026-02-05', 'Aktif'),
('AGT003', 'Budi Santoso', 'Laki-laki', 'Bogor', '2001-11-03', '085611223344', 'budi.santoso@email.com', 'Perum Puri Pamulang Blok B3 No. 7, Tangerang Selatan', '2026-03-18', 'Aktif'),
('AGT004', 'Dewi Lestari', 'Perempuan', 'Depok', '2004-01-29', '081377889900', 'dewi.lestari@email.com', 'Jl. Cinangka Raya No. 88, Sawangan, Depok', '2026-04-12', 'Non-Aktif'),
('AGT005', 'Rizky Pratama', 'Laki-laki', 'Bekasi', '2002-09-14', '087855667788', 'rizky.pratama@email.com', 'Jl. Puspitek Raya No. 21, Serpong, Tangerang Selatan', '2026-05-20', 'Aktif');
