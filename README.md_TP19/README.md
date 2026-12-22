# Character Manager FX v0.8 — Sprint #8

**Mata Kuliah:** Java Visual (SIH-6406)  
**Program Studi:** Sistem Informasi  
**Universitas Prima Indonesia (UNPRI)**

## 1. Deskripsi Project

Character Manager FX merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Aplikasi ini merupakan pengembangan dari Sprint #7 dengan menambahkan fitur Event Handling menggunakan Mouse Event, Key Event, dan Listener.

Pada Sprint #8, aplikasi dikembangkan agar pengguna dapat mengelola karakter dengan lebih mudah melalui interaksi pada form dan daftar karakter.

## 2. Teknologi yang Digunakan

- Java 21
- JavaFX 21
- FXML
- Maven
- Visual Studio Code
- Git dan GitHub

## 3. Fitur Aplikasi

### A. Pengelolaan Karakter
- Menambahkan karakter baru.
- Mengisi nama, level, dan tipe karakter.
- Menghapus karakter yang dipilih.
- Membersihkan form menggunakan tombol Reset.

### B. Event Handling

**1. Mouse Event**
- Mouse Entered: Memberikan efek ketika kursor diarahkan ke kartu karakter.
- Mouse Exited: Mengembalikan tampilan kartu ketika kursor meninggalkan kartu.
- Mouse Clicked: Memilih atau membatalkan pilihan karakter.
- Double Click: Mengambil nama karakter dan memasukkannya ke dalam kolom nama.

**2. Key Event**
- Tombol Escape digunakan untuk membersihkan form.
- Tombol Enter pada kolom level digunakan untuk menyimpan karakter.

**3. ChangeListener**
- Menghitung jumlah karakter yang diketik.
- Membatasi nama maksimal 20 karakter.
- Menonaktifkan tombol Simpan ketika nama masih kosong.
- Menghapus pesan error ketika pengguna mulai mengetik kembali.

### C. Filter Karakter
Pengguna dapat menampilkan karakter berdasarkan tipe:
- Semua Role
- Warrior
- Mage
- Archer
- Healer

Proses pencarian karakter berdasarkan tipe dilakukan melalui Model menggunakan method `findByType()`.

### D. Statistik Karakter
Aplikasi menampilkan:
- Total karakter.
- Rata-rata level.
- Jumlah karakter berdasarkan role.
- Karakter dengan level tertinggi.

## 4. Struktur Project

```text
character_manager_fx_kelompok6/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/unpri/charactermanager/
│       │       ├── CharacterManagerApp.java
│       │       ├── controller/
│       │       │   └── CharacterController.java
│       │       └── model/
│       │           ├── Character.java
│       │           ├── CharacterManager.java
│       │           └── CharacterType.java
│       │
│       └── resources/
│           └── view/
│               └── CharacterView.fxml
│
├── pom.xml
└── README.md
```

## 5. Cara Menjalankan Aplikasi

Pastikan Java dan Maven sudah terpasang.

Buka terminal pada folder project, kemudian jalankan perintah berikut:

**Membersihkan dan mengompilasi project:**

```bash
mvn clean compile
```

**Menjalankan aplikasi:**

```bash
mvn javafx:run
```

## 6. Pengujian Fitur Sprint #8

| No. | Pengujian | Hasil yang Diharapkan |
|---|---|---|
| 1 | Mengisi nama karakter | Nama berhasil dimasukkan |
| 2 | Nama lebih dari 20 karakter | Input dibatasi |
| 3 | Nama kosong | Tombol Simpan tidak aktif |
| 4 | Mengisi level karakter | Level dapat dimasukkan |
| 5 | Menyimpan karakter | Karakter masuk ke daftar |
| 6 | Memilih tipe karakter | Tipe berhasil dipilih |
| 7 | Mengarahkan mouse ke kartu | Efek hover muncul |
| 8 | Mengeluarkan mouse dari kartu | Efek hover hilang |
| 9 | Klik kartu karakter | Karakter terpilih |
| 10 | Klik kembali kartu terpilih | Pilihan dibatalkan |
| 11 | Double click kartu | Nama masuk ke form |
| 12 | Menekan Escape | Form dibersihkan |
| 13 | Menekan Enter pada level | Proses simpan dijalankan |
| 14 | Menggunakan filter role | Daftar sesuai tipe yang dipilih |
| 15 | Menghapus karakter | Karakter terhapus setelah konfirmasi |

## 7. Regression Testing Sprint #7

Pengujian regresi dilakukan untuk memastikan fitur dari Sprint #7 tetap berjalan setelah penambahan fitur Sprint #8.

| No. | Fitur Sprint #7 | Hasil Pengujian |
|---|---|---|
| 1 | Menambahkan karakter | Berjalan |
| 2 | Validasi nama karakter | Berjalan |
| 3 | Validasi level | Berjalan |
| 4 | Pemilihan tipe karakter | Berjalan |
| 5 | Statistik karakter | Berjalan |
| 6 | Menghapus karakter | Berjalan |

## 8. Handler Map

| Komponen | Event | Handler |
|---|---|---|
| Tombol Simpan | ActionEvent | handleSave() |
| Tombol Reset | ActionEvent | handleReset() |
| Tombol Hapus | ActionEvent | handleDelete() |
| Filter Role | ActionEvent | handleFilter() |
| Kolom Nama | KeyEvent | handleNameKey() |
| Kolom Level | ActionEvent | handleSave() |
| Kartu Karakter | MouseEvent | setOnMouseEntered() |
| Kartu Karakter | MouseEvent | setOnMouseExited() |
| Kartu Karakter | MouseEvent | setOnMouseClicked() |
| Kolom Nama | ChangeListener | textProperty().addListener() |

## 9. Dokumentasi Tampilan

Tambahkan screenshot hasil aplikasi pada bagian ini setelah program berhasil dijalankan.

### Screenshot 1 — Counter Nama Aktif

Menampilkan jumlah karakter yang sedang diketik pada kolom nama.

`![Counter Nama](![alt text](image.png))`

### Screenshot 2 — Mouse Hover

Menampilkan perubahan tampilan kartu ketika kursor diarahkan ke kartu karakter.

`![Mouse Hover](![alt text](image-1.png))`

### Screenshot 3 — Karakter Terpilih

Menampilkan kartu karakter yang sedang dipilih oleh pengguna.

`![Selected Card](![alt text](image-2.png))`

### Screenshot 4 — Filter Role Aktif

Menampilkan daftar karakter berdasarkan role yang dipilih.

`![Filter Role](![alt text](image-3.png))`

## 10 Dokumentasi Google Docs

Laporan analisis Event Handling dan MVC Sprint #8:

[Klik di sini untuk membuka Google Docs TP19](https://docs.google.com/document/d/1s7QYPyBGjvs5OB9Mt_Zn3She0jWJ2rWdR4B0mdr6Pn8/edit?usp=sharing)

## 11. Kesimpulan

Pada Sprint #8, Character Manager FX dikembangkan dengan menambahkan beberapa jenis Event Handling, yaitu Mouse Event, Key Event, dan ChangeListener.

Penambahan fitur tersebut membuat aplikasi lebih interaktif dan memudahkan pengguna dalam mengelola karakter. Selain itu, penerapan konsep MVC tetap dipertahankan agar bagian Model, View, dan Controller memiliki tugas masing-masing.

Dengan pengembangan ini, aplikasi Character Manager FX menjadi lebih lengkap dibandingkan versi Sprint #7.