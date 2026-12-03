## Project Individu — Penjualan Pulsa & Paket Data
Program konsol (command line) berbasis Java untuk simulasi penjualan pulsa dan paket data. Pengguna memasukkan nomor HP, memilih produk, memilih nominal/paket, menentukan jumlah, lalu program menampilkan struk transaksi beserta total harga.
Project ini merangkum materi dari pertemuan sebelumnya: input Scanner, percabangan, perulangan, method, enkapsulasi, dan pewarisan.

## Penjelasan Tiap File
## dataProduk.java

## Superclass yang menyimpan data umum sebuah produk.

Atribut private: namaProduk, harga, masaAktif.
Constructor default memberi nilai awal (string kosong dan 0).
Getter: getNamaProduk(), getHarga(), getMasaAktif().
Setter: setNamaProduk(), setHarga(), setMasaAktif().
Konsep: enkapsulasi, constructor, this.

## pulsa.java
## Subclass dataProduk untuk produk pulsa.

tampilPulsa() menampilkan daftar pulsa.
PilihPulsa(int pilihan) mengisi nama dan harga sesuai pilihan lewat setter.
Pilihan di luar 1–4 mengisi nama produk null dan menampilkan pesan "Pilihan pulsa tidak tersedia".
Pilihan	Produk	Harga
1	Pulsa 10000	Rp 12.000
2	Pulsa 25000	Rp 27.000
3	Pulsa 50000	Rp 52.000
4	Pulsa 100000	Rp 102.000

Pulsa tidak memiliki masa aktif, sehingga masaAktif tidak diisi.

## PaketData.java
## Subclass dataProduk untuk produk paket data.

TampilPaketData() menampilkan daftar paket.
PilihPaketData(int pilihan) mengisi nama, harga, dan masa aktif.
Pilihan di luar 1–4 mengisi nama produk null dan menampilkan pesan "Pilihan paket data tidak tersedia".
Pilihan	Produk	Harga	Masa Aktif
1	Paket Data 3GB	Rp 12.000	5 hari
2	Paket Data 7GB	Rp 20.000	10 hari
3	Paket Data 20GB	Rp 52.000	30 hari
4	Paket Data 50GB	Rp 102.000	30 hari

## Hasilpenjualan.java
## Kumpulan method pendukung transaksi.

HitungTotal(harga, jumlah) mengembalikan harga × jumlah.
TampilHasilPenjualan(...) mencetak struk: nomor HP, produk, harga, jumlah, masa aktif, dan total.
Baris masa aktif hanya dicetak jika nilainya bukan "-" (jadi tidak muncul untuk pulsa).

## PenjualanPulsaData.java
## Class utama yang mengatur seluruh alur program.

## Alur program:
1. Meminta nomor HP. Jika panjangnya lebih dari 15 karakter, tampil "Nomor HP tidak valid" dan diminta ulang (while).
2. Menampilkan menu produk: 1. Pulsa atau 2. Paket Data.
3. Berdasarkan pilihan (switch):
Pulsa → membuat objek pulsa, menampilkan daftar, meminta pilihan, lalu mengisi data produk.
Paket Data → membuat objek PaketData, menampilkan daftar, meminta pilihan, lalu mengisi data produk dan masa aktif.
Pilihan lain → tampil "Pilihan tidak valid" dan program berhenti.
4. Jika pilihan nominal/paket tidak tersedia (nama produk null), program berhenti.
5. Meminta jumlah. Jika <= 0, tampil "Jumlah harus lebih dari 0".
6. Jika valid, menghitung total lewat HitungTotal() dan mencetak struk lewat TampilHasilPenjualan().
