# Character Manager

Aplikasi desktop Java Swing untuk menampilkan daftar karakter, level, role, dan legenda role.

## Menjalankan aplikasi

Dengan JDK terpasang, dari direktori proyek jalankan:

```powershell
javac -d out src\com\unpri\charactermanager\model\*.java src\com\unpri\charactermanager\view\*.java
java -cp out com.unpri.charactermanager.view.MainWindow
```

## TP12 — Layout, UI Responsif & Analisis MVC

### Wireframe

```text
+-----------------------------------------------------------------------+
| Character Manager                                      (NORTH/header) |
| +------------------------------ Ringkasan -------------------------+ |
| | Total karakter | Jumlah role | Level tertinggi | Level rata-rata  | |
| +------------------------------------------------------------------+ |
+--------------------------------------------+--------------------------+
| Daftar karakter (CENTER, dapat di-scroll)  | Legenda role (EAST)      |
| +-------------------+ +-----------------+ | Tank                     |
| | Astra | Mage | 18 | | Bram | Tank | 12 | | Fighter                  |
| +-------------------+ +-----------------+ | Assassin                 |
| | ... kartu berikutnya dalam dua kolom ... | Mage                     |
| +-----------------------------------------+ | Marksman                 |
+--------------------------------------------+ Support                  +
| Siap - 10 karakter dimuat                                     v0.5    |
+-----------------------------------------------------------------------+
```

### Screenshot resize

Simpan screenshot hasil aplikasi yang benar-benar dijalankan pada lokasi berikut:

| Kondisi | File |
| --- | --- |
| Ukuran awal | `screenshots/tp12-ukuran-awal.png` |
| Jendela dilebarkan | `screenshots/tp12-dilebarkan.png` |
| Jendela dikecilkan hingga scrollbar terlihat | `screenshots/tp12-scrollbar.png` |

File gambar belum tersedia di workspace ini. Ambil screenshot aplikasi pada tiap kondisi dan simpan dengan nama di atas sebelum mengumpulkan tugas.

### Pengamatan resize

| Kondisi | Prediksi | Hasil yang perlu diamati |
| --- | --- | --- |
| Ukuran awal | Kartu muncul dalam dua kolom; legenda tetap di sisi kanan; status berada di bawah. | Catat apakah susunan awal sesuai prediksi. |
| Jendela dilebarkan | Area CENTER memperoleh ruang tambahan, sementara kartu tetap dalam dua kolom dan legenda tetap EAST. | Catat perubahan lebar kartu dan ruang kosong. |
| Jendela dikecilkan | Ukuran isi melebihi viewport secara vertikal sehingga scrollbar vertikal muncul. | Catat kapan scrollbar mulai terlihat dan apakah teks masih terbaca. |

### Struktur dan pilihan layout

`MainWindow` menggunakan `BorderLayout` sebagai layout utama dengan header, daftar karakter, legenda, dan bar status pada empat wilayahnya. Header membungkus judul dan panel ringkasan; panel ringkasan memakai `GridLayout` 2×2 agar empat statistik memiliki sel yang seragam. Daftar karakter disusun di panel `GridLayout` dua kolom, ditempatkan pada NORTH panel pembungkus, lalu panel pembungkus menjadi isi `JScrollPane`. Legenda dibuat dengan `BoxLayout.Y_AXIS`, sedangkan bar status memakai `BorderLayout` agar teks status dan versi berada di sisi yang berlawanan.

Panel tambahan yang dipilih adalah ringkasan statistik `GridLayout` 2×2 karena setiap statistik merupakan pasangan label dan nilai yang mudah dibandingkan dalam kisi teratur. `FlowLayout` ditolak untuk ringkasan karena ukuran konten yang berbeda dapat membuat susunan berubah baris ketika lebar jendela berubah; `GridLayout` menjaga empat posisi tetap rata. Untuk daftar kartu, `GridLayout` dipilih supaya karakter terlihat sebagai kisi yang konsisten, sedangkan `BoxLayout` lebih sesuai untuk legenda satu kolom daripada daftar dua kolom.

### Analisis Layout & MVC

Tautan Google Docs untuk analisis Bagian D: **belum ditambahkan — tempel URL dokumen Google Docs Anda di sini.**

Draf analisis minimal 500 kata tersedia di [`docs/TP12-layout-mvc.md`](https://docs.google.com/document/d/1PGIsv6VKSc-8P_6g9-udFmOOsfmxgHwXD4YvTtooF8g/edit?usp=sharing). Salin dan sesuaikan dengan pengamatan serta kata-kata Anda sendiri sebelum dimasukkan ke Google Docs.
