## Pertemuan 05–06 – Encapsulation (Concept)

**Tujuan: memahami konsep encapsulation dengan class dan mengimplementasikannya dalam program Java.**

Konsep yang dipelajari:

* Class sebagai blueprint (variabel sebagai status, method sebagai perilaku) dan objek sebagai instance dari class.
* Abstraction: menggunakan objek tanpa perlu mengetahui detail cara kerjanya.
* Encapsulation (information hiding): atribut dideklarasikan private, lalu diakses lewat method get dan set yang public.
* Tiga tingkat akses: private (hanya dalam kelas itu sendiri), protected (kelas itu dan turunannya), public (semua kelas).
* Getter (membaca nilai) dan setter (mengubah nilai).
* Manfaat: kontrol atribut lebih baik, atribut bisa dibuat read-only atau write-only, kode fleksibel, dan data lebih aman.
* Constructor: method khusus untuk inisialisasi objek, namanya sama dengan nama kelas dan tidak memiliki tipe kembalian.

Program: dataProduk (Pertemuan05 dan Pertemuan06) dengan atribut namaProduk, harga, masaAktif yang bersifat private, lengkap dengan constructor, getter, dan setter.
