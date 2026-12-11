## Pertemuan7 — Call Stack, Tipe Primitif vs Referensi
## Materi
Call stack: tumpukan pemanggilan method. Saat method dipanggil, sebuah call frame ditumpuk; saat method selesai, frame dilepas dan eksekusi kembali ke pemanggilnya (prinsip LIFO).
Call frame: ruang memori tiap method untuk menyimpan parameter dan variabel lokalnya sendiri. Variabel di satu method tidak terlihat oleh method lain.
Tipe primitif (int, double, dst.): saat dikirim ke method, yang dikirim adalah salinan nilai, sehingga variabel asli tidak berubah (pass by value).
Tipe referensi (objek): yang dikirim adalah alamat (referensi) objek, sehingga perubahan di dalam method ikut mengubah objek aslinya.
Nested class: class di dalam class lain (static class warna).

## ReferenceVariables.java
## Mendemonstrasikan variabel referensi.

Objek warna bernilai "Biru" dikirim ke ubahWarna() yang mengubahnya menjadi "hijau".
Hasil: perubahan terlihat di main karena yang dikirim adalah referensi objek.

## CallingSequence.java
## Mendemonstrasikan urutan pemanggilan method.

Alur: main → pesanan1() → pesanan2() → pesanan3().
Setelah pesanan3() selesai, eksekusi kembali berurutan ke pesanan2(), pesanan1(), lalu main mencetak "Program selesai".

## CallFrameSimpleVariable.java
## Mendemonstrasikan call frame dengan variabel primitif.

main punya a = 20, lalu memanggil umur(a) yang menghitung y = x + 10.
Hasil: a tetap 20, b bernilai 30 (x hanyalah salinan dari a).
Bandingkan dengan ReferenceVariables: primitif tidak berubah, objek berubah.
