# Character Manager FX v0.7 — Kelompok 6

Aplikasi **Character Manager** merupakan pengembangan dari versi sebelumnya menggunakan Java Swing (v0.6) menjadi JavaFX dan FXML (v0.7). Aplikasi ini digunakan untuk mengelola data karakter RPG dengan menerapkan konsep Pemrograman Berorientasi Objek (PBO) dan pola arsitektur Model-View-Controller (MVC).

**Mata Kuliah:** Java Visual (SIH-6406)  
**Universitas:** Universitas Prima Indonesia (UNPRI)  
**Program Studi:** Sistem Informasi

## Repository GitHub

https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6.git

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| [Alivia Neisya Putri Prastomo] | [253303621232] | Model Manager | [Aliviaviaa17] | feature/model |
| [Intan Thia Olivia Br Hutabarat] | [253303621259] | View Manager | [intanolivia3021] | feature/view |
| [Herdianta Yuventus Tarigan] | [253303621206] | Controller Manager | [herdiantatarigansibero] | feature/controller |

## Teknologi yang Digunakan

- Java 17
- JavaFX 21
- Maven
- FXML
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## Fitur Aplikasi

1. Menambahkan karakter RPG.
2. Mengelola data karakter menggunakan Model dan CharacterManager.
3. Menggunakan empat jenis karakter:
   - WARRIOR
   - MAGE
   - ARCHER
   - HEALER
4. Menampilkan karakter dalam bentuk kartu.
5. Menampilkan rata-rata level karakter.
6. Melakukan validasi input nama dan level.
7. Menampilkan pesan kesalahan apabila input tidak sesuai.
8. Menggunakan tombol Simpan dan Reset.
9. Menggunakan arsitektur MVC untuk memisahkan Model, View, dan Controller.

## Cara Menjalankan Project

### 1. Clone Repository

```bash
git clone https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6.git
```

### 2. Masuk ke Folder Project

```bash
cd character_manager_fx_kelompok6
```

### 3. Menjalankan Aplikasi

```bash
mvn clean javafx:run
```

Pastikan Java dan Maven sudah terinstal serta konfigurasi JavaFX pada `pom.xml` sudah sesuai.

## Struktur Project

```text
character_manager_fx_kelompok6/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unpri/charactermanager/
│   │   │       ├── CharacterManagerApp.java
│   │   │       ├── model/
│   │   │       │   ├── Character.java
│   │   │       │   ├── CharacterManager.java
│   │   │       │   └── CharacterType.java
│   │   │       └── view/
│   │   │           └── CharacterController.java
│   │   │
│   │   └── resources/
│   │       └── view/
│   │           └── CharacterView.fxml
│   │
│   └── test/
│       └── java/
│           └── com/unpri/charactermanager/
│               └── model/
│                   └── ModelCheck.java
│
├── docs/
│   ├── 01-kosong.png
│   ├── 02-data.png
│   ├── 03-error.png
│   └── 04-scene-builder.png
│
├── CONTRACT.md
├── pom.xml
└── README.md
```

## Alur Kerja MVC

Contoh alur ketika pengguna menekan tombol Simpan:

1. **View:** Pengguna mengisi data karakter dan menekan tombol Simpan.
2. **Controller:** `CharacterController` menerima perintah melalui method `handleSave()`.
3. **Model:** Controller memanggil `CharacterManager.addCharacter()` untuk menambahkan karakter.
4. **Controller:** Memperbarui tampilan melalui method `refreshList()`.
5. **View:** Kartu karakter dan informasi status diperbarui sesuai data terbaru.

Dengan penerapan MVC, setiap bagian aplikasi memiliki tanggung jawab masing-masing sehingga kode lebih terstruktur dan mudah dikembangkan.

## Screenshot Aplikasi

### 1. Tampilan Aplikasi Kosong

![Aplikasi Kosong](docs/01-kosong.png)

### 2. Tampilan Aplikasi dengan Data Karakter

![Aplikasi dengan Data](docs/02-data.png)

### 3. Pesan Error Validasi

![Pesan Error](docs/03-error.png)

### 4. Tampilan Scene Builder

![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih dari Ketergantungan GUI

Model dibuat terpisah dari JavaFX dan Java Swing agar dapat digunakan tanpa bergantung pada komponen tampilan.

Perintah pengecekan:

```bash
grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
```

**Hasil yang diharapkan:** Tidak ditemukan ketergantungan JavaFX maupun Java Swing pada package Model.

## Tabel Pengujian Aplikasi

| No | Input / Skenario | Hasil yang Diharapkan | Hasil Aktual | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Pesan nama wajib diisi | [Isi hasil] | Controller |
| 2 | Level 0 | Pesan level tidak valid | [Isi hasil] | Model / Controller |
| 3 | Level negatif | Pesan level tidak valid | [Isi hasil] | Model / Controller |
| 4 | Nama karakter duplikat | Karakter tidak dapat ditambahkan | [Isi hasil] | Model |
| 5 | Nama karakter valid | Karakter berhasil ditambahkan | [Isi hasil] | Model |
| 6 | Level valid | Level diterima | [Isi hasil] | Model |
| 7 | Jenis karakter tidak dipilih | Pesan validasi ditampilkan | [Isi hasil] | Controller |
| 8 | Tombol Reset ditekan | Form kembali kosong | [Isi hasil] | Controller |
| 9 | Menambahkan beberapa karakter | Semua karakter tampil pada kartu | [Isi hasil] | View / Controller |
| 10 | Menghitung rata-rata level | Rata-rata level ditampilkan dengan benar | [Isi hasil] | Model / View |

## Kolaborasi Git dan GitHub

Pengembangan aplikasi dilakukan secara berkelompok dengan menggunakan Git dan GitHub untuk mengelola kode program.

Pembagian branch:

- `main` : Branch utama untuk menggabungkan hasil pengembangan.
- `feature/model` : Pengembangan bagian Model.
- `feature/view` : Pengembangan tampilan aplikasi menggunakan JavaFX dan FXML.
- `feature/controller` : Pengembangan Controller untuk menghubungkan Model dan View.

Setiap anggota mengerjakan bagian masing-masing pada branch yang telah ditentukan. Setelah fitur selesai, perubahan diajukan melalui Pull Request untuk diperiksa dan digabungkan ke branch utama.

**Merge Strategy:** [Squash and merge / Merge commit]

**Pull Request yang sudah di-merge:**

1. [PR Model – Link Pull Request]
2. [PR View – Link Pull Request]
3. [PR Controller – Link Pull Request]

## Pembagian Kerja Kelompok

Pengembangan Character Manager FX v0.7 dibagi menjadi tiga bagian utama berdasarkan konsep MVC.

1. **Model Manager:** Bertanggung jawab membuat class Character, CharacterManager, dan CharacterType serta mengatur data, aturan, dan validasi karakter.
2. **View Manager:** Bertanggung jawab membuat desain tampilan aplikasi menggunakan JavaFX, FXML, dan Scene Builder.
3. **Controller Manager:** Bertanggung jawab menghubungkan tampilan dengan Model serta mengatur interaksi pengguna melalui event handler.

Setiap anggota bekerja pada branch masing-masing dan melakukan kolaborasi melalui GitHub.

## Analisis Individu

Analisis individu dibuat dalam Google Docs sebagai bagian dari penilaian tugas.

- **[Nama 1]:** [Link Google Docs]
- **[Nama 2]:** [Link Google Docs]
- **[Nama 3]:** [Link Google Docs]

---

**Character Manager FX v0.7 — Kelompok 6**  
Universitas Prima Indonesia (UNPRI)  
Program Studi Sistem Informasi  
Mata Kuliah Java Visual (SIH-6406)