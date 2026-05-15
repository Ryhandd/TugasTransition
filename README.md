# Tugas Pemrograman Mobile: Implementasi Transition Drawable

Proyek ini mendemonstrasikan penggunaan Transition Drawable di Android untuk menciptakan efek transisi antara dua gambar (lampu menyala dan lampu mati) yang dikendalikan melalui Button dan Timer.

## Deskripsi Tugas
Aplikasi ini mensimulasikan saklar lampu dengan logika sebagai berikut:
* Perubahan Visual: Menggunakan file XML di folder drawable untuk mengatur transisi antara dua aset gambar (lampu_on dan lampu_off).
* Kontrol Manual: Menekan tombol "On/Off" akan memicu fungsi startTransition atau reverseTransition pada drawable tersebut.
* Auto-Off Timer: Ketika lampu dinyalakan, sistem di MainActivity.java akan menjalankan handler/timer yang secara otomatis mematikan lampu setelah durasi 5 detik.

## Komponen Utama
* Drawable XML: File resources yang mendefinisikan item transition antara foto lampu mati dan menyala.
* MainActivity.java: Mengelola logika klik tombol dan pengaturan delay 5 detik untuk mematikan lampu secara otomatis.
* Layout: Menggunakan ImageView untuk menampilkan foto dan Button sebagai pemicu aksi.

## Cara Menjalankan
1. Pastikan kedua aset foto lampu sudah tersedia di folder res/drawable.
2. Buka proyek di Android Studio.
3. Jalankan aplikasi pada Emulator atau Device fisik.
4. Klik tombol On untuk melihat transisi lampu menyala, dan tunggu 5 detik untuk melihat lampu mati secara otomatis.

---

## Identitas Mahasiswa
* Nama: Rayhand N. U. Wumu
* NIM: 24024010
* Kelas: 4TI1
* Program Studi: Teknik Informatika

---
*Dokumentasi ini dibuat untuk keperluan akademik - 2026*