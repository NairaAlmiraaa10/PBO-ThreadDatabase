# LUMINA – Studio Foto


**Nama:** NAIRA ALMIRA  
**NIM:** F1D02510085   
**Materi:** Thread dan Database

## Deskripsi Project
LUMINA merupakan database untuk sistem manajemen studio foto yang terdiri dari beberapa tabel dengan fungsi dan informasi yang berbeda. Pada project Java ini, aplikasi difokuskan pada pengelolaan data ruangan studio menggunakan Java Swing yang terhubung dengan database MySQL.

Aplikasi ini dibuat untuk menerapkan konsep CRUD, DAO (Data Access Object), JDBC, Transaction, dan Thread pada pemrograman Java.

## Fitur Aplikasi
Aplikasi ini memiliki fitur pengelolaan data pada tabel `Ruangan_Studio`, yaitu:
- **Create:** Menambahkan data ruangan studio.
- **Read:** Menampilkan data ruangan dari database.
- **Update:** Mengubah informasi ruangan.
- **Delete:** Menghapus data ruangan.
- **Reset:** Mengosongkan seluruh kolom input.
- **Thread:** Menjalankan proses database di background agar GUI tetap responsif.
- **Status Proses:** Menampilkan informasi seperti "Saving...", "Loading...", "Updating...", dan "Deleting...".
- **Transaction:** Menggunakan commit dan rollback untuk mengelola perubahan data.

## Teknologi yang Digunakan
- Java
- Java Swing (GUI)
- MySQL
- JDBC (Java Database Connectivity)
- MySQL Connector/J
- SwingWorker

## Struktur Project
```text
LUMINA/
│
├── src/
│   ├── DBConnectTest.java
│   └── RuanganDAO.java
│
└── Referenced Libraries/
    └── mysql-connector-j.jar
```

## Konfigurasi Database

Database yang digunakan adalah `lumina`, yang memiliki beberapa tabel untuk mendukung sistem manajemen studio foto.

Pada aplikasi Java ini, tabel yang dikelola adalah `Ruangan_Studio` dengan kolom:

| Nama Kolom | Tipe Data |
|---|---|
| id_ruangan | VARCHAR |
| nama_ruangan | VARCHAR |
| kapasitas | INT |
| status | VARCHAR |

Konfigurasi koneksi database terdapat pada file `RuanganDAO.java`:

```java
private String url = "jdbc:mysql://localhost:3306/lumina";
private String user = "root";
private String pass = "";
```

## Cara Menjalankan Aplikasi

1. Pastikan MySQL sudah berjalan.
2. Pastikan database `lumina` sudah tersedia.
3. Pastikan tabel `Ruangan_Studio` sudah tersedia.
4. Tambahkan MySQL Connector/J ke Referenced Libraries.
5. Buka project menggunakan Visual Studio Code atau IDE Java lainnya.
6. Jalankan file `DBConnectTest.java`.

## Penerapan Materi

### 1. DAO (Data Access Object)
Pemisahan pengelolaan database dan tampilan GUI dilakukan menggunakan dua kelas, yaitu `DBConnectTest` dan `RuanganDAO`.

### 2. JDBC
Koneksi database dilakukan menggunakan JDBC dengan komponen Connection, PreparedStatement, dan ResultSet.

### 3. CRUD
Operasi Create, Read, Update, dan Delete diterapkan untuk mengelola data pada tabel `Ruangan_Studio`.

### 4. Transaction
Pengelolaan transaksi database menggunakan `setAutoCommit(false)`, `commit()`, dan `rollback()`.

### 5. Thread
Proses database dijalankan menggunakan SwingWorker pada background thread sehingga GUI tetap responsif selama proses database berlangsung.

### 6. GUI
Tampilan aplikasi dibuat menggunakan Java Swing dengan form input, tombol CRUD, tabel data, dan label status proses.

---

## Dokumentasi Aplikasi

### 1. Tampilan Tambah Data
Screenshot berikut menunjukkan proses penambahan data ruangan studio melalui form aplikasi.

<img width="728" height="422" alt="Screenshot 2026-12-22 193018" src="https://github.com/user-attachments/assets/8b610e6e-9818-4d22-8ffc-1e907e34db37" />


### 2. Tampilan Hapus Data
Screenshot berikut menunjukkan proses penghapusan data ruangan studio melalui aplikasi.

<img width="671" height="413" alt="Screenshot 2026-12-22 193039" src="https://github.com/user-attachments/assets/5427a075-e79d-4bb0-bf1a-ba88ac1990b0" />


### 3. Tampilan Hapus Data
Screenshot berikut menunjukkan proses mengubah informasi ruangan studio yang sudah tersimpan di database.

<img width="683" height="384" alt="Screenshot 2026-12-22 193107" src="https://github.com/user-attachments/assets/489829c7-0cea-4a6d-8dcf-459add0323e2" />

