# CONTRACT.md

# Character Manager v0.7

## 1. Tujuan Project

Project ini merupakan pengembangan Character Manager v0.6 yang sebelumnya menggunakan Java Swing menjadi Character Manager v0.7 menggunakan JavaFX dan FXML.

Project dikerjakan menggunakan pola MVC (Model, View, Controller).

## 2. Pembagian Tugas

### Model Manager

Branch: `feature/model`

File yang dikerjakan:

- `Character.java`
- `CharacterType.java`
- `CharacterManager.java`
- `ModelCheck.java`

Tugas:

- Mengelola data karakter.
- Mengelola jenis karakter.
- Mengelola daftar karakter.
- Menghitung rata-rata level.
- Memastikan `getAverageLevel()` menghasilkan 0 jika data kosong.
- Membuat minimal 6 pemeriksaan pada `ModelCheck`.
- Tidak menggunakan JavaFX atau Swing.

### View Manager

Branch: `feature/view`

File yang dikerjakan:

- `CharacterView.fxml`

Tugas:

- Membuat tampilan menggunakan Scene Builder.
- Menggunakan `BorderPane`.
- Membuat form input karakter.
- Membuat area daftar atau kartu karakter.
- Membuat tombol Simpan dan Reset.
- Membuat label rata-rata level.
- Membuat status bar.
- Tidak memasukkan logika bisnis ke FXML.

### Controller Manager

Branch: `feature/controller`

File yang dikerjakan:

- `pom.xml`
- `CharacterManagerApp.java`
- `CharacterController.java`

Tugas:

- Mengatur konfigurasi Maven dan JavaFX.
- Memuat file FXML.
- Menghubungkan Model dan View.
- Membuat `initialize()`.
- Membuat `setManager()`.
- Membuat `handleSave()`.
- Membuat `handleReset()`.
- Membuat `refreshList()`.

## 3. Kesepakatan FXML

Root layout:

- `BorderPane`

Nama komponen (`fx:id`):

| Komponen        | fx:id                |
| --------------- | -------------------- |
| Nama karakter   | `nameField`          |
| Jenis karakter  | `typeComboBox`       |
| Level karakter  | `levelField`         |
| Daftar karakter | `characterContainer` |
| Rata-rata level | `averageLevelLabel`  |
| Status aplikasi | `statusLabel`        |
| Tombol Simpan   | `saveButton`         |
| Tombol Reset    | `resetButton`        |

Event tombol:

- Simpan: `#handleSave`
- Reset: `#handleReset`

## 4. Kesepakatan Model

Kelas yang digunakan:

- `Character`
- `CharacterType`
- `CharacterManager`

Ketentuan:

- Aturan bisnis mengikuti Model v0.6.
- Model tidak boleh menggunakan JavaFX atau Swing.
- `getAverageLevel()` menghasilkan 0 jika data kosong.
- Method yang digunakan Controller harus sesuai dengan implementasi Model yang sebenarnya.

## 5. Kesepakatan Controller

Method yang harus tersedia:

- `initialize()`
- `setManager(CharacterManager manager)`
- `handleSave()`
- `handleReset()`
- `refreshList()`

Controller bertugas mengatur komunikasi antara Model dan View.

## 6. Alur Aplikasi

1. Aplikasi dijalankan.
2. `CharacterManagerApp` memuat FXML.
3. Controller menerima `CharacterManager` melalui `setManager()`.
4. Pengguna memasukkan data karakter.
5. Pengguna menekan tombol Simpan.
6. Controller meneruskan data ke Model.
7. Model mengelola data karakter.
8. Controller memperbarui daftar karakter.
9. Rata-rata level diperbarui.
10. Tombol Reset mengosongkan form.

## 7. Aturan GitHub

Branch utama:

- `main`

Branch anggota:

- `feature/model`
- `feature/view`
- `feature/controller`

Ketentuan:

- Dilarang commit langsung ke `main`.
- Minimal 5 commit bermakna setiap anggota.
- Minimal 2 Pull Request setiap anggota.
- PR pertama adalah skeleton.
- PR kedua adalah final.
- Minimal 1 approval sebelum merge.
- Setiap anggota melakukan review silang.
- Hasil akhir diberi tag `v0.7`.

## 8. Cara Menjalankan Aplikasi

Gunakan perintah:

```bash
mvn clean javafx:run
```

Aplikasi harus dapat dibuka dan tombol Simpan serta Reset harus berfungsi dengan baik.

## 9. Kesepakatan Tim

Semua anggota wajib:

- Bekerja sesuai pembagian MVC.
- Mengubah file sesuai tanggung jawab.
- Melakukan commit bertahap.
- Melakukan Pull Request.
- Melakukan review kode.
- Menguji aplikasi setelah integrasi.
