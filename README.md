# Aplikasi Pencatat Film

## Deskripsi
Aplikasi Pencatat Film merupakan aplikasi berbasis desktop yang dibuat menggunakan bahasa pemrograman Java. Aplikasi ini digunakan untuk mencatat dan mengelola data film dengan bantuan database MySQL.

Aplikasi ini menggunakan Java Swing sebagai antarmuka pengguna, JDBC untuk menghubungkan Java dengan database, serta Thread untuk menjalankan proses database di latar belakang agar aplikasi tetap responsif.

## Teknologi yang Digunakan
- Java
- Java Swing
- MySQL
- JDBC (MySQL Connector/J)
- Laragon
- Visual Studio Code

## Fitur Aplikasi
1. **Tambah Film**: Menambahkan data film baru.
2. **Tampilkan Film**: Menampilkan seluruh data film dari database.
3. **Edit Film**: Mengubah informasi film yang telah tersimpan.
4. **Hapus Film**: Menghapus data film dari database.
5. **Bersihkan Form**: Mengosongkan kembali input.
6. **Pilihan Genre**: Memilih genre film melalui dropdown.
7. **Pilihan Rating**: Memilih rating film dari 0.0 sampai 10.0.


## Struktur Database

Nama database: `db_film`

Nama tabel: `film`

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| id | INT | Primary Key, Auto Increment |
| judul | VARCHAR(100) | Judul film |
| genre | VARCHAR(50) | Genre film |
| rating | DOUBLE | Rating film |

## Penerapan Thread dan Database

Dalam aplikasi ini, Thread digunakan untuk menjalankan operasi database di latar belakang.

Operasi yang menggunakan Thread meliputi:
- Menyimpan data film.
- Mengambil data film.
- Memperbarui data film.
- Menghapus data film.

Sementara itu, `SwingUtilities.invokeLater()` digunakan untuk memperbarui komponen GUI setelah proses database selesai.

Dengan penerapan tersebut, proses database tidak dijalankan langsung pada Event Dispatch Thread (EDT), sehingga antarmuka aplikasi tetap responsif.

## Tujuan Pembuatan
Aplikasi ini dibuat sebagai latihan penerapan materi Thread dan Database pada Java, khususnya dalam menghubungkan aplikasi desktop dengan MySQL serta menerapkan operasi CRUD menggunakan JDBC.

<img width="731" height="590" alt="photo_6073623780421997806_x" src="https://github.com/user-attachments/assets/f224fcde-2c21-47bb-8da0-9da99b86f6f8" />
<img width="730" height="591" alt="photo_6073623780421997805_x" src="https://github.com/user-attachments/assets/a36dd152-a385-43a0-8bcd-b6ef6c2de098" />




