# CHARACTER MANAGER FX – TP19 / AP26
## Sprint #8: Event Handling – Mouse, Key, Listener & Analisis MVC

Nama : Intan Thia Olivia Br Hutabarat
NIM  : 253303621259
Mata Kuliah : Java Visual TP19

---

## 1. Deskripsi Proyek

Character Manager FX merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter game.

Pada Sprint #8, aplikasi dikembangkan dengan menambahkan berbagai fitur Event Handling yang melibatkan Mouse Event, Keyboard Event, dan ChangeListener.

Pengembangan ini merupakan kelanjutan dari Character Manager v0.7 dengan tetap mempertahankan fitur-fitur sebelumnya serta menerapkan konsep Model-View-Controller (MVC).

## 2. Tujuan Pengembangan

Tujuan dari pengembangan Sprint #8 adalah:

1. Memahami dan menerapkan konsep Event Handling pada JavaFX.
2. Mengimplementasikan Mouse Event dan Keyboard Event.
3. Menggunakan ChangeListener untuk memantau perubahan input.
4. Menerapkan pemisahan tanggung jawab antara Model, View, dan Controller.
5. Mengembangkan fitur filter karakter berdasarkan tipe.
6. Melakukan pengujian terhadap fitur baru dan fitur sebelumnya.

## 3. Fitur dan Implementasi

### A. ChangeListener dan Validasi Form

- Menampilkan penghitung karakter dengan format `n/20`.
- Menggunakan ChangeListener untuk memantau perubahan teks.
- Tombol Save dinonaktifkan apabila nama kosong atau melebihi batas karakter.
- Pesan kesalahan dibersihkan ketika pengguna memperbaiki input.
- Form dapat direset menggunakan tombol Escape.

### B. Mouse Event

- Hover pada kartu karakter untuk memberikan respons visual.
- Klik kartu untuk memilih karakter.
- Klik kembali untuk membatalkan pilihan apabila didukung implementasi.
- Double-click pada kartu untuk menyalin atau memfokuskan informasi karakter.
- Tombol Delete untuk menghapus karakter yang dipilih.

### C. Keyboard Event

- Tombol Escape digunakan untuk mereset form.
- Tombol Delete digunakan untuk menghapus karakter yang dipilih.
- Interaksi keyboard membantu pengguna mengoperasikan aplikasi dengan lebih mudah.

### D. Filter Karakter

- Filter karakter berdasarkan tipe.
- Menggunakan method `findByType()` pada Model.
- Menampilkan jumlah karakter yang sesuai dengan filter.
- Header menampilkan jumlah karakter dengan format `n dari total`.
- Filter harus tetap aman ketika nilai tipe karakter bernilai null.

### E. Custom Feature

Fitur tambahan yang dikembangkan:

**[Tuliskan nama fitur tambahan yang benar-benar kamu implementasikan di sini.]**

Deskripsi: Fitur tambahan ini dikembangkan untuk meningkatkan kemudahan penggunaan aplikasi Character Manager FX.

---

## 4. Struktur Proyek

```text
character_manager_fx_kelompok6/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unpri/charactermanager/
│   │   │       ├── CharacterManagerApp.java
│   │   │       ├── controller/
│   │   │       │   └── CharacterController.java
│   │   │       └── model/
│   │   │           ├── Character.java
│   │   │           ├── CharacterManager.java
│   │   │           └── CharacterType.java
│   │   │
│   │   └── resources/
│   │       └── view/
│   │           └── CharacterView.fxml
│   │
│   └── test/
│
├── screenshots/
│   ├── counter.png
│   ├── hover.png
│   ├── selected-card.png
│   └── filter.png
│
├── pom.xml
├── CONTRACT.md
├── .gitignore
└── README.md
```

*Catatan: Sesuaikan struktur folder dengan lokasi file sebenarnya di repository.*

---

## 5. Penerapan Arsitektur MVC

### Model

Model bertanggung jawab terhadap pengelolaan data dan logika karakter.

- `Character.java`: Menyimpan informasi karakter.
- `CharacterManager.java`: Mengelola data karakter, pencarian berdasarkan tipe, dan penghapusan karakter.
- `CharacterType.java`: Mendefinisikan tipe karakter.

Method penting yang digunakan:

- `findByType()`
- `removeCharacter(String)`

### View

View bertanggung jawab menampilkan antarmuka aplikasi.

- `CharacterView.fxml`: Mengatur tampilan aplikasi.
- Menampilkan form input karakter.
- Menampilkan daftar kartu karakter.
- Menampilkan filter dan informasi statistik.

### Controller

Controller bertanggung jawab menghubungkan Model dan View.

- `CharacterController.java`: Mengatur interaksi pengguna.
- Mengelola Mouse Event.
- Mengelola Keyboard Event.
- Mengatur ChangeListener.
- Mengatur validasi input.
- Mengatur filter karakter.
- Memperbarui tampilan berdasarkan perubahan data.

---

## 6. Event Handler Map

| Komponen | Event | Fungsi |
|---|---|---|
| nameField | ChangeListener | Memperbarui penghitung karakter |
| nameField | ChangeListener | Memvalidasi input nama |
| saveButton | ActionEvent | Menambahkan karakter |
| Reset Button | ActionEvent | Mengosongkan form |
| Form | KeyEvent ESC | Mereset form |
| Character Card | Mouse Enter | Menampilkan efek hover |
| Character Card | Mouse Exit | Menghilangkan efek hover |
| Character Card | Mouse Click | Memilih karakter |
| Character Card | Mouse Double Click | Menyalin atau memfokuskan informasi karakter |
| Character Card | KeyEvent DELETE | Menghapus karakter terpilih |
| filterCombo | ChangeListener | Memperbarui filter karakter |
| Filter Header | Perubahan data | Memperbarui jumlah karakter |

---

## 7. Dokumentasi Screenshot

Screenshot digunakan sebagai bukti bahwa fitur-fitur Sprint #8 telah diimplementasikan.

### A. Character Counter (n/20)

Menampilkan penghitung karakter ketika pengguna mengetik nama karakter.

![Character Counter]![alt text](<Screenshot 2026-12-23 064703.png>)

### B. Hover Character Card

Menampilkan perubahan tampilan ketika kursor diarahkan ke kartu karakter.

![Hover Character]![alt text](<Screenshot 2026-12-23 064937.png>)

### C. Selected Character Card

Menampilkan kondisi kartu karakter setelah dipilih dan informasi karakter yang dipilih.

![Selected Character]![alt text](<Screenshot 2026-12-23 065339.png>)

### D. Active Filter dan Character Count

Menampilkan filter tipe karakter yang aktif serta jumlah karakter dengan format `n dari total`.

![Character Filter]![alt text](<Screenshot 2026-12-23 065554.png>)

---

## 8. Pengujian Aplikasi

Pengujian dilakukan untuk memastikan seluruh fitur berjalan sesuai dengan kebutuhan tugas TP19.

### A. Test Case

| No. | Skenario Pengujian | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Mengisi nama karakter | Nama berhasil dimasukkan | Belum diuji |
| 2 | Mengosongkan nama | Tombol Save nonaktif | Belum diuji |
| 3 | Mengisi nama lebih dari batas | Tombol Save nonaktif | Belum diuji |
| 4 | Mengubah teks nama | Counter diperbarui | Belum diuji |
| 5 | Memperbaiki input yang salah | Pesan error dibersihkan | Belum diuji |
| 6 | Menekan tombol Escape | Form direset | Belum diuji |
| 7 | Mengarahkan kursor ke kartu | Efek hover muncul | Belum diuji |
| 8 | Mengarahkan kursor keluar kartu | Efek hover hilang | Belum diuji |
| 9 | Klik kartu karakter | Karakter terpilih | Belum diuji |
| 10 | Klik dua kali kartu | Informasi disalin atau difokuskan | Belum diuji |
| 11 | Menekan tombol Delete | Karakter terpilih dihapus | Belum diuji |
| 12 | Memilih filter WARRIOR | Karakter WARRIOR ditampilkan | Belum diuji |
| 13 | Memilih filter MAGE | Karakter MAGE ditampilkan | Belum diuji |
| 14 | Mengubah filter menjadi semua | Seluruh karakter ditampilkan | Belum diuji |
| 15 | Menggunakan filter dengan data null | Aplikasi tetap berjalan | Belum diuji |

**Catatan:** Perbarui kolom hasil aktual berdasarkan pengujian yang benar-benar dilakukan.

### B. Regression Testing Character Manager v0.7

Pengujian regresi dilakukan untuk memastikan fitur dari Sprint sebelumnya tetap berjalan setelah penambahan fitur Sprint #8.

| No. | Fitur v0.7 | Hasil Pengujian |
|---|---|---|
| 1 | Menambahkan karakter | Belum diuji |
| 2 | Validasi nama karakter | Belum diuji |
| 3 | Memilih tipe karakter | Belum diuji |
| 4 | Memilih level karakter | Belum diuji |
| 5 | Menampilkan daftar karakter | Belum diuji |
| 6 | Mengelola data karakter | Belum diuji |

---

## 9. Git dan GitHub

Pengembangan proyek menggunakan Git dan GitHub sebagai version control untuk mengelola perubahan kode serta kolaborasi antaranggota kelompok.

Branch yang digunakan:

- `main`
- `feature/model`
- `feature/view`
- `feature/controller`

Pengembangan dilakukan melalui branch masing-masing dan diintegrasikan ke branch utama dengan tetap mempertahankan riwayat Sprint #7.

Setiap perubahan dikembangkan menggunakan Conventional Commits dengan pesan commit yang jelas dan sesuai dengan perubahan kode.

Contoh commit:

```bash
git add .
git commit -m "feat: add character event handling"
git commit -m "feat: implement character filtering"
git commit -m "fix: improve input validation"
git commit -m "feat: add keyboard shortcuts"
git commit -m "test: add character event test cases"
git commit -m "docs: update TP19 README"
```

Minimal terdapat 6 commit yang bermakna sesuai ketentuan tugas.

## 10. Cara Menjalankan Aplikasi

### Persyaratan

- JDK 21
- Apache Maven
- Visual Studio Code
- Java Extension Pack

### Langkah Menjalankan

Clone repository:

```bash
git clone https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6.git
```

Masuk ke folder proyek:

```bash
cd character_manager_fx_kelompok6
```

Membersihkan project:

```bash
mvn clean
```

Compile project:

```bash
mvn compile
```

Menjalankan aplikasi:

```bash
mvn javafx:run
```

---

## 11. Dokumentasi Analisis Google Docs

Dokumentasi analisis konseptual MVC dan Event Handling dikerjakan secara terpisah menggunakan Google Docs.

Dokumen membahas enam topik analisis sesuai instruksi tugas TP19 dengan panjang minimal 500 kata.

**Link Google Docs:**

https://docs.google.com/document/d/1j6mj9R4UrE4bQsu1E4wSdxGJKDleLxv74A09ACU7dG0/edit?usp=sharing

Nama dokumen:

`JavaVisual_TP19_[253303621259]_[Intan Thia Olivia Br Hutabarat]`

Pengaturan akses dokumen: Anyone with the link – Viewer.

---

## 12. Repository GitHub

Repository proyek Character Manager FX Kelompok 6:

[https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6]

---

## 13. Kesimpulan

Melalui pengembangan Character Manager FX Sprint #8, mahasiswa dapat memahami penerapan Event Handling pada JavaFX, termasuk Mouse Event, Keyboard Event, dan ChangeListener.
Selain itu, pengembangan ini memperkuat pemahaman mengenai arsitektur Model-View-Controller (MVC), pengelolaan data karakter, validasi input, serta pengujian aplikasi.
Dengan adanya pengembangan Sprint #8, aplikasi Character Manager FX menjadi lebih interaktif dan memberikan pengalaman penggunaan yang lebih baik.