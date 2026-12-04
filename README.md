# Sistem-Penentuan-Prioritas-Penggunaan-Laboratorium-Komputer

# PROJECT UTS ALGORITMA PEMROGRAMAN
Studi kasus bebas : Sistem Penentuan Prioritas Penggunaan Laboratorium Komputer
                    (berdasarkan jenis kegiatan, urgensi, dan durasi)
Bahasa            : Java
Nama              : Randyka Aditya Pratama
NIM               : 2609076039

# ISI BERKAS
  src/Main.java                      Source code program
  dokumen/pseudocode.docx            Pseudocode
  dokumen/flowchart.png              Flowchart
  dokumen/laporan.docx / .pdf        Laporan proyek
  pengujian/tabel_pengujian.xlsx     Tabel data uji dan hasil

# CARA MENJALANKAN (butuh JDK 11 atau lebih baru)
  1. Buka terminal/CMD di folder src
  2. Kompilasi : javac Main.java
  3. Jalankan  : java Main
  (Alternatif JDK 11+: java Main.java)

# MENU
  1. Tambah permintaan penggunaan lab (maks. 20)
  2. Lihat daftar permintaan
  3. Peringkat prioritas
  4. Susun jadwal harian
  5. Cari permintaan berdasarkan nama
  6. Hapus satu permintaan
  7. Informasi program
  8. Keluar

# PENILAIAN (skor maks. 100)
  Jenis kegiatan : Ujian 40, Praktikum 30, Penelitian/Skripsi 25,
                   Pelatihan/Workshop 15, Organisasi/Lainnya 10
  Urgensi 1-5    : tingkat x 8 (maks. 40)
  Durasi         : <= 2 jam = 20, <= 4 jam = 12, > 4 jam = 5
  Prioritas      : TINGGI >= 80, SEDANG >= 60, RENDAH < 60

# CATATAN
  Angka desimal boleh memakai koma atau titik (contoh 1,5 atau 1.5).
  Durasi harus kelipatan 0,5 jam. Bobot skor adalah kebijakan contoh.

# SUMBER REFERENSI
  Dokumentasi resmi Java (Oracle): https://docs.oracle.com/en/java/javase/21/docs/api/

  # ALGORITMA PROGRAM Sistem Prioritas Penggunaan Laboratorium Komputer
Randyka Aditya Pratama - 2609076039
1.	Mulai.
2.	Tentukan konstanta: MAKS_DATA = 20, durasi minimal 0,5 jam dan maksimal 8 jam, bobot urgensi = 8, batas TINGGI = 80, batas SEDANG = 60.
3.	Siapkan lima jenis kegiatan beserta skornya: Ujian 40, Praktikum 30, Penelitian/Skripsi 25, Pelatihan/Workshop 15, Organisasi/Lainnya 10.
4.	Buat array nama, jenis, urgensi, durasi, skor, dan kategori, lalu atur banyak = 0.
5.	Tampilkan menu utama beserta jumlah data tersimpan (banyak dari 20), lalu baca pilihan. Jika input bukan angka, anggap pilihan = 0.
6.	Jika pilihan 3 atau 4 dan banyak > 0, urutkan data dengan bubble sort: skor terbesar lebih dulu; jika sama, urgensi lebih tinggi; jika sama, durasi lebih singkat; jika sama, yang lebih dulu masuk.
7.	Cabangkan sesuai pilihan: 1 ke langkah 8; 2 ke langkah 15; 3 ke langkah 17; 4 ke langkah 18; 5 ke langkah 23; 6 ke langkah 26; 7 ke langkah 28; 8 atau selain itu ke langkah 29.
8.	Menu 1 (Tambah): jika banyak sudah 20, tampilkan "Daftar penuh" lalu ke langkah 30; jika tidak, lanjut ke langkah 9.
9.	Baca nama kegiatan; ulangi sampai tidak kosong.
10.	Tampilkan lima jenis kegiatan, lalu baca jenis (1 sampai 5) dan urgensi (1 sampai 5); ulangi sampai valid.
11.	Baca durasi (0,5 sampai 8 jam, kelipatan 0,5, boleh memakai koma atau titik); ulangi sampai valid.
12.	Hitung skor durasi: jika durasi ≤ 2 jam maka 20; jika tidak, periksa durasi ≤ 4 jam maka 12; jika tidak, 5.
13.	Hitung skor = skor jenis + (urgensi × 8) + skor durasi. Kategori: skor ≥ 80 TINGGI; jika tidak, skor ≥ 60 SEDANG; jika tidak, RENDAH.
14.	Simpan data pada indeks banyak, tambah banyak dengan 1, tampilkan skor dan kategori data baru, lalu ke langkah 30.
15.	Menu 2 (Lihat): jika banyak = 0, tampilkan "Belum ada data" lalu ke langkah 30. Jika tidak, tampilkan tiap permintaan (nama, jenis, urgensi, durasi, skor, kategori) sambil menjumlah total jam, total skor, dan cacah tiap kategori.
16.	Tampilkan jumlah permintaan, total durasi, rata-rata skor (total skor ÷ banyak), dan cacah kategori, lalu ke langkah 30.
17.	Menu 3 (Peringkat): jika banyak = 0, tampilkan "Belum ada data". Jika tidak, tampilkan peringkat sesuai hasil pengurutan beserta rincian skor (jenis + urgensi + durasi). Lalu ke langkah 30.
18.	Menu 4 (Jadwal): jika banyak = 0, tampilkan "Belum ada data" lalu ke langkah 30. Jika tidak, baca jam buka (0 sampai 23) dan jam tutup (buka + 1 sampai 24), lalu hitung kapasitas = tutup − buka.
19.	Atur kursor = jam buka, terpakai = 0, dan tandai semua data belum terjadwal.
20.	Telusuri data sesuai peringkat: jika kursor + durasi ≤ jam tutup, jadwalkan dari kursor sampai kursor + durasi, majukan kursor, tambah terpakai, dan tandai terjadwal; jika tidak, lewati dan periksa data berikutnya.
21.	Tampilkan permintaan yang belum terjadwal sebagai "ditunda".
22.	Tampilkan jumlah terjadwal, jam terpakai, dan utilisasi lab = terpakai ÷ kapasitas × 100 persen, lalu ke langkah 30.
23.	Menu 5 (Cari): jika banyak = 0, tampilkan "Belum ada data" lalu ke langkah 30. Jika tidak, baca kata kunci (tidak kosong) dan ubah ke huruf kecil.
24.	Periksa setiap nama kegiatan (huruf kecil); jika memuat kata kunci, tampilkan datanya dan tambah cacah ditemukan.
25.	Jika ditemukan = 0, tampilkan "Tidak ada yang cocok"; jika tidak, tampilkan jumlah yang ditemukan. Lalu ke langkah 30.
26.	Menu 6 (Hapus): jika banyak = 0, tampilkan "Tidak ada data untuk dihapus" lalu ke langkah 30. Jika tidak, baca nomor (1 sampai banyak) dan konfirmasi (y/n).
27.	Jika jawaban y, geser semua data setelah nomor itu satu posisi ke kiri, kurangi banyak dengan 1, dan tampilkan "Permintaan dihapus"; jika bukan y, tampilkan "Penghapusan dibatalkan". Lalu ke langkah 30.
28.	Menu 7 (Informasi): tampilkan rumus skor, bobot tiap faktor, dan batas kategori, lalu ke langkah 30.
29.	Jika pilihan 8, tampilkan "Program selesai" lalu ke langkah 31; jika pilihan di luar 1 sampai 8, tampilkan "Pilihan menu tidak valid".
30.	Tampilkan "Tekan Enter untuk kembali", baca Enter, lalu kembali ke langkah 5.
31.	Selesai.


  # Flowchart
  <img width="1801" height="1526" alt="flowchart" src="https://github.com/user-attachments/assets/a5e8a99d-7e7a-4825-b9b3-26158480c241" />

