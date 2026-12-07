CREATE DATABASE IF NOT EXISTS db_inventaris;
USE db_inventaris;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(30) NOT NULL UNIQUE,
  password CHAR(64) NOT NULL,
  nama_lengkap VARCHAR(50) NOT NULL
);

-- password disimpan terenkripsi SHA-256. Login: admin / admin123
INSERT INTO users (username, password, nama_lengkap)
VALUES ('admin', SHA2('admin123', 256), 'Administrator');

CREATE TABLE IF NOT EXISTS barang (
  kode_barang VARCHAR(10) PRIMARY KEY,
  nama_barang VARCHAR(50) NOT NULL,
  kategori VARCHAR(30) NOT NULL,
  jumlah INT NOT NULL,
  harga DECIMAL(12,2) NOT NULL,
  tanggal_masuk DATE NOT NULL
);

INSERT INTO barang VALUES
('BRG001','Laptop Asus A416','Elektronik',5,7500000,'2026-11-01'),
('BRG002','Proyektor Epson','Elektronik',2,6200000,'2026-11-05'),
('BRG003','Spidol Whiteboard','Alat Tulis',40,12000,'2026-11-10'),
('BRG004','Kursi Kantor','Furniture',15,450000,'2026-11-15'),
('BRG005','Kertas A4 80gr','Perlengkapan',30,55000,'2026-11-20');
