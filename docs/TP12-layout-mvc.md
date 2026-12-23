# Draf Analisis TP12 — Layout dan MVC

> Gunakan sebagai bahan belajar, sesuaikan dengan pengamatan aplikasi yang benar-benar dijalankan, lalu tulis ulang dengan kata-kata sendiri sebelum dikumpulkan.

## 1. Layout manager dan preferred size

Menentukan posisi komponen Swing dengan `setLayout(null)` dan `setBounds` terlihat cepat untuk contoh kecil, tetapi rapuh ketika aplikasi digunakan pada kondisi nyata. Setiap komponen harus diberi koordinat dan ukuran secara manual. Jika teks diterjemahkan, font sistem lebih besar, Look and Feel berbeda, atau jendela diubah ukurannya, batas lama tidak otomatis dihitung ulang. Akibatnya komponen dapat saling menimpa, terpotong, atau menyisakan ruang kosong. Pengembang juga harus mengulang logika perhitungan posisi untuk setiap ukuran jendela dan setiap variasi konten.

Layout manager mengurangi masalah tersebut dengan membuat aturan susunan, bukan menyimpan koordinat tetap. `BorderLayout`, misalnya, mengalokasikan area berdasarkan wilayah; `GridLayout` membagi ruang menjadi sel; dan `BoxLayout` mengatur komponen berurutan pada satu sumbu. Layout manager mempertimbangkan ukuran minimum, maksimum, dan terutama preferred size komponen untuk menghitung kebutuhan ruang. Preferred size adalah ukuran yang disarankan komponen atau container, bukan janji bahwa ukurannya tidak akan berubah. `pack()` pada frame menggunakan preferred size seluruh isi sebagai dasar ukuran awal. Setelah itu, layout manager dapat membagi ulang ruang ketika ukuran frame berubah.

## 2. Layout default dan komponen pada constraint yang sama

`JPanel` secara default menggunakan `FlowLayout`. Artinya, komponen anak diletakkan berurutan dalam satu baris dan berpindah ke baris berikutnya jika ruang tidak cukup. Content pane milik `JFrame` secara default menggunakan `BorderLayout`. Keduanya memiliki perilaku berbeda, sehingga memahami container yang menjadi target pemanggilan `add` penting: `add` pada frame akan menambahkan komponen ke content pane, sedangkan `add` pada panel mengacu ke layout panel tersebut.

Untuk kode `frame.add(a, BorderLayout.CENTER); frame.add(b, BorderLayout.CENTER);`, kedua komponen memakai constraint CENTER yang sama. `BorderLayout` hanya menyediakan satu slot CENTER. Penambahan komponen kedua menggantikan komponen pertama pada slot tersebut, sehingga komponen `b` yang akan tampak dan `a` tidak lagi menjadi isi CENTER. Kode itu tidak membuat kedua komponen bertumpuk sebagai daftar. Jika keduanya harus terlihat, masukkan ke sebuah panel perantara dengan layout yang cocok, lalu tambahkan panel itu ke CENTER.

## 3. Lima wilayah BorderLayout dan panel pembungkus

`BorderLayout` menyediakan NORTH, SOUTH, EAST, WEST, dan CENTER. NORTH dan SOUTH menggunakan tinggi preferred komponen dan membentang sepanjang lebar container; EAST dan WEST menggunakan lebar preferred dan mengambil tinggi ruang tengah; CENTER menerima sisa ruang. Ketika frame membesar, CENTER biasanya menjadi wilayah yang bertambah luas, sementara sisi-sisi tetap mempertahankan ukuran yang diperlukan kontennya. Saat ruang mengecil, komponen dapat dipadatkan atau tampak terpotong bila ukuran minimum keseluruhan tidak terpenuhi. Dalam aplikasi ini header diletakkan di NORTH, daftar di CENTER, legenda di EAST, dan status di SOUTH; WEST sengaja tidak digunakan.

Grid kartu dimasukkan ke NORTH sebuah panel pembungkus sebelum panel itu menjadi isi `JScrollPane`. Panel pembungkus memisahkan kebutuhan susunan kartu dari tugas scroll pane. Grid menghitung ukuran alami dari kartu-kartunya, sementara scroll pane mengelola viewport dan scrollbar berdasarkan selisih antara ukuran isi dan viewport. Scroll pane sendiri bukan tempat untuk menambahkan setiap kartu secara langsung: ia memiliki viewport untuk satu komponen tampilan. Karena grid berada di dalam panel pembungkus, seluruh kumpulan kartu dapat digulir sebagai satu konten.

## 4. GridLayout dan BoxLayout

`GridLayout` membagi container ke sejumlah baris dan kolom, lalu memberikan ukuran sel yang seragam. Sifat ini cocok untuk kartu karakter yang ingin ditampilkan sebagai kisi dua kolom: tiap kartu mendapat area yang konsisten, sehingga daftar lebih mudah dipindai. Konsekuensinya, perubahan lebar tidak mengubah jumlah kolom yang dipilih; kartu hanya berbagi ulang lebar yang tersedia. Untuk daftar yang harus selalu satu kolom, `BoxLayout` pada sumbu Y akan lebih cocok.

Legenda memiliki pola berbeda dari daftar kartu. Item legenda adalah label pendek yang perlu disusun satu di bawah yang lain, sehingga `BoxLayout.Y_AXIS` membuat urutannya jelas tanpa memaksa semua elemen menjadi sel kisi. `Box.createVerticalStrut` menambah jarak tetap antara item, sedangkan `Box.createVerticalGlue` menyerap ruang ekstra agar daftar tetap berada di bagian atas. Target constructor `BoxLayout` harus container legenda yang benar karena layout tersebut mengatur container spesifik itu.

## 5. MVC, package view, dan pembaruan Swing

Kode yang mengatur komponen, layout, dan presentasi sebaiknya berada di package `view`. Model menyimpan konsep dan data karakter, misalnya nama, tipe, serta level; view bertugas menyajikannya. Pemisahan ini membuat perubahan tampilan tidak perlu mengubah definisi data. Contohnya, daftar saat ini ditampilkan sebagai kartu berisi `JLabel`. Jika desain baru membutuhkan tabel, view dapat mengganti panel kartu dengan `JTable` dan model tabel yang membaca data karakter yang sama. Tipe dan level karakter tidak perlu didefinisikan ulang hanya karena bentuk tampilannya berubah.

Pemisahan juga mempermudah pengujian: validasi level atau aturan karakter dapat diuji tanpa membuat jendela, sedangkan layout dapat diperiksa tanpa mencampur aturan bisnis. Di aplikasi yang lebih besar, controller atau action listener dapat menangani interaksi pengguna dan meminta perubahan pada model, lalu view memperbarui tampilan berdasarkan perubahan tersebut.

Jika komponen ditambahkan setelah jendela sudah tampil, Swing perlu diberi tahu bahwa geometri container mungkin berubah. `revalidate()` meminta hierarki komponen menjalankan ulang validasi layout sehingga ukuran dan posisi dihitung kembali. `repaint()` meminta area yang berubah digambar ulang. Keduanya memiliki tujuan berbeda: menggambar ulang saja tidak selalu menghitung ulang layout, sementara validasi layout saja tidak selalu langsung memperbarui piksel yang terlihat. Pola yang umum setelah menambahkan komponen secara dinamis adalah memanggil `revalidate()` lalu `repaint()` pada container yang sesuai.
