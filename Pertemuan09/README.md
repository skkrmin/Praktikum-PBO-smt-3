## Pertemuan 09 – Inheritance (Case Study)

**Tujuan: menerapkan inheritance pada studi kasus nyata, yaitu penjualan produk pulsa dan paket data.**

Konsep yang dipelajari:

* Hierarchical inheritance pada studi kasus: dataProduk sebagai superclass, PaketData dan pulsa sebagai subclass.
* Superclass dataProduk menyimpan atribut umum yang private (namaProduk, harga, masaAktif) beserta getter dan setter, sehingga tidak perlu ditulis ulang di setiap subclass (code reuse).
* Subclass memanggil constructor induk dengan super().
* Subclass mengisi atribut milik superclass lewat setter (setNamaProduk(), setHarga(), setMasaAktif()), karena atribut private tidak dapat diakses langsung.
* Setiap subclass menambahkan perilaku khususnya sendiri: menampilkan daftar produk dan memilih produk dengan switch – case.
* Penanganan pilihan yang tidak tersedia lewat default.

Program:

1. File dataProduk yaitu sebagai Superclass dengan Atribut namaProduk, harga, masaAktif dengan constructor, getter, dan setter
2. File PaketData	yaitu sebagai Subclass dengan method TampilPaketData() menampilkan 4 pilihan paket (3GB, 7GB, 20GB, 50GB), PilihPaketData(int) mengisi nama, harga, dan masa aktif
3. File pulsa yaitu sebagai	Subclass dengan method tampilPulsa() menampilkan 4 pilihan pulsa (10.000, 25.000, 50.000, 100.000), PilihPulsa(int) mengisi nama dan harga

