## Pertemuan4 — Method
## Materi
Method: blok kode bernama yang bisa dipanggil berulang kali, sehingga program lebih rapi dan tidak berulang-ulang.
Parameter: data yang dikirim ke method, contoh HitungTotal(int harga, int jumlah).
Return value: method yang mengembalikan hasil memakai return dan tipe data hasilnya ditulis sebelum nama method (int).
Method void: method yang tidak mengembalikan nilai, hanya menjalankan aksi (misalnya mencetak).
Kata kunci static: method bisa dipanggil tanpa membuat objek.
Membandingkan String: gunakan .equals(), bukan ==. Operator ! membalik hasil kondisi.

## Hasilpenjualan.java
Dua method untuk transaksi penjualan produk (pulsa/paket data).

HitungTotal(harga, jumlah) mengembalikan harga × jumlah.
TampilHasilPenjualan(...) mencetak detail transaksi; masa aktif hanya tampil jika nilainya bukan "-".
