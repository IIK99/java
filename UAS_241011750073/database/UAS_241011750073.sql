-- Database: UAS_241011750073
-- Nama    : Iik Muhamad Ikmal
-- NIM     : 241011750073
-- Kelas   : 04sifm001
-- Tema    : Aplikasi Pendataan Produk & Katalog Toko (Digit Akhir NIM: 3)

CREATE DATABASE IF NOT EXISTS UAS_241011750073;
USE UAS_241011750073;

DROP TABLE IF EXISTS tb_login;
CREATE TABLE tb_login (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO tb_login (username, password) VALUES
('admin', 'admin123'),
('iik', 'iik123');

DROP TABLE IF EXISTS tb_produk;
CREATE TABLE tb_produk (
    kode_produk VARCHAR(15) NOT NULL PRIMARY KEY,
    nama_produk VARCHAR(100) NOT NULL,
    kondisi VARCHAR(20) NOT NULL,
    harga INT NOT NULL,
    tgl_masuk DATE NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    status VARCHAR(30) NOT NULL,
    deskripsi TEXT NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO tb_produk (kode_produk, nama_produk, kondisi, harga, tgl_masuk, kategori, status, deskripsi) VALUES
('PRD001', 'Mouse Wireless Logitech M221', 'Baru', 185000, '2026-12-01', 'Elektronik', 'Tersedia', 'Mouse wireless silent click warna hitam, garansi resmi 1 tahun.'),
('PRD002', 'Kemeja Flanel Kotak Lengan Panjang', 'Baru', 145000, '2026-12-03', 'Pakaian', 'Tersedia', 'Bahan katun flanel lembut ukuran L, cocok untuk kuliah dan kerja.'),
('PRD003', 'Buku Tulis Campus 50 Lembar (Pack)', 'Baru', 42000, '2026-12-05', 'ATK', 'Tersedia', 'Isi 10 buku per pack, kertas tebal 70 gsm tidak tembus tinta.'),
('PRD004', 'Kopi Arabika Gayo 250gr', 'Baru', 75000, '2026-12-08', 'Makanan & Minuman', 'Stok Menipis', 'Biji kopi sangrai medium roast asal Aceh Gayo, kemasan zip lock.'),
('PRD005', 'Monitor LED LG 22 Inch Full HD', 'Bekas', 950000, '2026-12-10', 'Elektronik', 'Habis', 'Unit display toko kondisi mulus 95%, lengkap kabel HDMI dan adaptor.');
