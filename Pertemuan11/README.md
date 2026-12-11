## Soal 1 Tebak Output(try, catch, finally)
Pada awal program, perintah System.out.println("A") dijalankan sehingga huruf A muncul. 
Setelah itu, program mencoba mengambil data pada indeks ke-3 dari array angka.
Namun, array tersebut hanya memiliki 3 data, yaitu pada indeks 0, 1, dan 2. 
Karena itu, terjadi error ArrayIndexOutOfBoundsException. 
Exception tersebut kemudian ditangani oleh blok catch, sehingga huruf C ditampilkan. 
Huruf B tidak ikut tercetak karena terjadi exception sebelum perintah untuk menampilkan huruf B dijalankan.
Setelah itu, blok finally tetap dijalankan dan menampilkan huruf D. 
Terakhir, program melanjutkan perintah setelah blok try-catch-finally, yaitu menampilkan huruf E.
**OUTPUT**
A
C
D
E

## Soal 2 Identifikasi Jenis Exception
Pada nomor 1, ArithmeticException terjadi karena program melakukan pembagian bilangan bulat dengan nol (15 / 0).
Pada nomor 2, NullPointerException terjadi karena variabel nama memiliki nilai null, tetapi program tetap mencoba menggunakan method length() untuk menghitung panjang teks.
Pada nomor 3, NumberFormatException terjadi karena program mencoba mengubah teks "sepuluh" menjadi tipe data integer, padahal teks tersebut bukan angka yang dapat dikonversi menjadi bilangan bulat.
Pada nomor 4, ArrayIndexOutOfBoundsException terjadi karena program mencoba mengambil data pada indeks ke-5, sedangkan array data hanya memiliki dua elemen, yaitu indeks 0 dan 1.

## Soal 3 Cari dan Perbaiki Bug (Debugging)
Terdapat dua kesalahan pada kode awal, yaitu:
**Kesalahan 1: Urutan blok catch tidak tepat**
Pada kode awal, catch (Exception e) diletakkan sebelum catch (InputMismatchException e).
Hal ini menyebabkan error karena InputMismatchException merupakan turunan dari class Exception. Jadi, blok exception yang lebih khusus harus diletakkan terlebih dahulu sebelum exception yang lebih umum.
**Kesalahan 2: Tidak ada perintah untuk membuang input yang salah**
Ketika pengguna memasukkan huruf atau teks, program akan mengalami InputMismatchException. Namun, input yang salah masih tersimpan di dalam Scanner.
Akibatnya, ketika perulangan dilakukan kembali, Scanner akan membaca input yang sama dan menghasilkan error lagi.
**Penjelasan beberapa bagian kode yang diperbaiki:**
1. import java.util.InputMismatchException; digunakan untuk memanggil class exception yang menangani kesalahan ketika input tidak sesuai dengan tipe data yang diminta.
2. while (true) digunakan agar program terus melakukan pengulangan sampai mendapatkan input yang benar.
3. try digunakan untuk menjalankan proses input umur.
4. catch (InputMismatchException e) digunakan untuk menangani kesalahan ketika pengguna memasukkan input selain angka.
5. sc.next() digunakan untuk membuang input yang salah agar program dapat menerima input baru.
6. break digunakan untuk menghentikan perulangan ketika input umur berhasil dimasukkan.

