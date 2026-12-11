## Pertemuan3 — Control Statement
Materi

Percabangan: program memilih alur eksekusi berdasarkan kondisi.
if, else if, else: memeriksa kondisi secara berurutan, hanya blok pertama yang bernilai benar yang dijalankan.
Operator perbandingan: >, <, >=, <=, ==, != yang menghasilkan nilai true/false.
Operator modulus (%): menghasilkan sisa bagi, berguna untuk menentukan ganjil/genap.
switch-case: alternatif if-else bila satu variabel dibandingkan dengan banyak nilai tetap. Memakai break agar tidak lanjut ke case berikutnya dan default untuk nilai di luar daftar.
Urutan kondisi penting: pada DiskonBelanja, syarat terbesar (>= 250000) harus dicek lebih dulu.

DiskonBelanja.java
## Menghitung diskon berdasarkan total pembelian.

Total Pembelian	Diskon
≥ Rp 250.000	30%
≥ Rp 200.000	15%
Di bawah itu	0%
Output: total pembelian, persentase diskon, jumlah diskon, dan total bayar.

GanjilGenap.java
## Menentukan apakah bilangan ganjil atau genap.

Logika: jika bilangan % 2 == 0 maka genap, selain itu ganjil.

BilanganTerbesar.java
## Membandingkan dua bilangan dan menampilkan yang terbesar.

Catatan: jika kedua bilangan sama, program tidak menampilkan output (belum ada else).

NamaHari.java
## Menampilkan nama hari dari kode angka (0 = Minggu sampai 6 = Sabtu).
Memakai switch-case; kode di luar 0–6 menampilkan "Kode hari tidak valid".
