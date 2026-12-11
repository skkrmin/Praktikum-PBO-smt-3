## Pertemuan5 — Class, Objek & Enkapsulasi
## Materi
Class: cetak biru yang mendefinisikan atribut (data) dan method (perilaku).
Objek: hasil pembuatan dari class memakai new.
Enkapsulasi: menyembunyikan data agar tidak diubah sembarangan dari luar class.
Access modifier: private (hanya bisa diakses di dalam class) dan public (bisa diakses dari mana saja).
Getter & setter: method public untuk membaca (getX) dan mengubah (setX) atribut private.
Constructor: method khusus (namanya sama dengan class) yang otomatis berjalan saat objek dibuat, dipakai untuk memberi nilai awal.
Kata kunci this: merujuk ke objek itu sendiri, membedakan atribut class dari parameter yang namanya sama.

## dataProduk.java
Class penyimpan data produk.

Atribut private: namaProduk, harga, masaAktif.
Constructor default mengisi nilai awal (string kosong dan 0).
Getter: getNamaProduk(), getHarga(), getMasaAktif().
Setter: setNamaProduk(), setHarga(), setMasaAktif().
