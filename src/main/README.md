# Character Manager FX v0.7 — Kelompok [Kode Kelompok]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran

| Nama                              | NIM            | Peran              | Username GitHub | Branch             |
| --------------------------------- | -------------- | ------------------ | --------------- | ------------------ |
| [Alivia Neisya Putri.P ]          | [253303621232] | Model Manager      | [username]      | feature/model      |
| [Intan Thia Olivia Br Hutabarat ] | [253303621259] | View Manager       | [username]      | feature/view       |
| [Herdianta Yuventus Tarigan]      | [253303621206] | Controller Manager | [username]      | feature/controller |

## Teknologi

Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan

    git clone [https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6.git]
    cd [character_manager_fx_kelompok6]
    mvn javafx:run

## Struktur Project

    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)

View (klik Simpan)
-> Controller.handleSave()
-> Model.addCharacter()
-> Controller.refreshList()
-> View (kartu dan bar status diperbarui)

## Screenshot

![Aplikasi kosong](docs/01-kosong.png)
![Aplikasi berisi data](docs/02-data.png)
![Pesan error validasi](docs/03-error.png)
![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih

Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: (kosong)

## Tabel Uji

| No  | Input           | Hasil diharapkan         | Hasil nyata | Lapisan yang menangkap |
| --- | --------------- | ------------------------ | ----------- | ---------------------- |
| 1   | Nama kosong     | Pesan "Nama wajib diisi" | [isi]       | Model / Controller     |
| 2   | Level 0         | Pesan level tidak valid  | [isi]       | [isi]                  |
| ... | ...             | ...                      | ...         | ...                    |
| 10  | [kasus sendiri] | [isi]                    | [isi]       | [isi]                  |

## Kolaborasi Git

- Merge strategy: [Squash and merge / Merge commit]
- Pull Request yang sudah merged:
  - [PR #1 judul](https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6/pull/1)
  - [PR #4 judul](https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6/pull/4)
  - [PR #5 judul](https://github.com/herdiantatarigansibero-oss/character_manager_fx_kelompok6/pull/5)

## Analisis Individu (Google Docs, Bagian E di AP22)

- [Nama 1]: [link]
- [Nama 2]: [link]
- [Nama 3]: [link]
