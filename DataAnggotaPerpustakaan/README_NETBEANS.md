# Data Anggota Perpustakaan (Java Swing + MySQL + JasperReports)

Proyek ini disusun untuk memenuhi **Tugas Individu Pemrograman Berorientasi Obyek (Java II)** Program Studi Sistem Informasi, Universitas Pamulang.

## Struktur Package
- `koneksi/Koneksi.java` : Koneksi JDBC ke database MySQL `db_perpustakaan`.
- `form/FormLogin.java` : Validasi login user ke tabel `users` dan memulai session.
- `form/MenuUtama.java` : Menu utama (`JFrame` + `JDesktopPane`), menampilkan username aktif, akses form & laporan, serta tombol Logout dengan konfirmasi.
- `form/FormAnggota.java` : Form `JInternalFrame` untuk CRUD (Create, Read, Update, Delete), Pencarian, Reset, validasi input & format tanggal (`YYYY-MM-DD`), serta cetak laporan JasperReports.
- `report/LaporanAnggota.jrxml` : Template laporan JasperReports Data Anggota Perpustakaan.
- `database/perpustakaan.sql` : Skrip SQL pembuatan database `db_perpustakaan`, tabel `users` & `anggota`, beserta data awal.

## Cara Menjalankan di Apache NetBeans
1. **Import Database**:
   - Nyalakan MySQL (melalui Laragon / XAMPP).
   - Buka phpMyAdmin (`http://localhost/phpmyadmin`), buat atau langsung **Import** file `database/perpustakaan.sql`.
   - Jika MySQL Anda menggunakan password selain kosong (`""`), sesuaikan `PASSWORD` di `src/koneksi/Koneksi.java`.
2. **Buka Project di Apache NetBeans**:
   - Ekstrak file ZIP ini, lalu di NetBeans pilih **File -> Open Project...** dan arahkan ke folder `DataAnggotaPerpustakaan`.
   - Jika NetBeans menanyakan *Project Problems* atau `build-impl.xml`, klik kanan project -> **Properties** untuk mengonfirmasi JDK.
3. **Tambahkan Library (Wajib)**:
   - Klik kanan **Libraries** pada project -> **Add JAR/Folder...**, lalu tambahkan:
     - `mysql-connector-j-8.x.x.jar` (MySQL JDBC Driver)
     - Library **JasperReports** (`jasperreports-6.x.x.jar` beserta dependensinya seperti `commons-beanutils`, `commons-collections4`, `commons-digester`, `commons-logging`, `itext` / `openpdf`, dll.).
4. **Compile Report (.jrxml -> .jasper)**:
   - Buka `src/report/LaporanAnggota.jrxml` di Jaspersoft Studio atau plugin iReport NetBeans dan klik **Compile Report** untuk menghasilkan `LaporanAnggota.jasper` di folder `src/report/`.
   - *(Catatan: Kode di `MenuUtama.java` juga sudah mendukung kompilasi otomatis dari `.jrxml` jika `.jasper` belum ada, selama library compiler JasperReports terpasang).*
5. **Jalankan Aplikasi**:
   - Klik kanan `FormLogin.java` -> **Run File** (atau tekan `F6` untuk menjalankan Main Class `form.FormLogin`).
   - Akun login default:
     - Username: `admin` | Password: `admin123`
     - Username: `petugas` | Password: `petugas123`
