## Pertemuan8 — Pewarisan (Inheritance)
## Materi
Inheritance: sebuah class (subclass/child) mewarisi atribut dan method dari class lain (superclass/parent) memakai kata kunci extends.
Manfaat: kode yang sama tidak perlu ditulis ulang (reusability), dan hubungan antar class lebih jelas (hubungan "is-a": Anggur adalah Buah).
Single inheritance: satu subclass mewarisi dari satu superclass (Fruits, person).
Multilevel inheritance: pewarisan berjenjang, cucu mewarisi dari anak dan kakek (DataEmployee).
Subclass bisa menambah atribut/method sendiri selain yang diwarisi.
Beberapa class dalam satu file: hanya satu class yang boleh public dan namanya harus sama dengan nama file.

## Fruits.java
## Pewarisan satu tingkat pada buah-buahan.

Superclass Fruitss: atribut warna dan method tampilWarna().
Subclass Anggur, Mangga, Jeruk: masing-masing punya method rasa() sendiri.

## person.java
## Pewarisan satu tingkat pada data orang.

Superclass personn: atribut nama, umur, dan method tampilData().
Subclass Student (method belajar()) dan Teacher (method mengajar()).

## DataEmployee.java
## Pewarisan bertingkat.

Hierarki: Employee → Manager → SeniorManager.
Employee: nama, gaji, TampilkanData().
Manager: menambah MengaturTim().
SeniorManager: menambah MengelolaPerusahaan() dan mewarisi semua milik Manager dan Employee.
