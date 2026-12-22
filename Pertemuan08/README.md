## Pertemuan 08–09 – Inheritance (Basic and Case Study)

**Tujuan: memahami inheritance dan mengimplementasikannya dalam program Java.**

Konsep yang dipelajari:

* Inheritance: kelas baru (subclass) dibuat dari kelas yang sudah ada (superclass) dengan extends.
* Alasan menggunakan inheritance: penggunaan ulang kode (code reuse), method overriding (dasar polimorfisme), dan abstraksi.
* Jenis inheritance di Java:
* Single: satu subclass dari satu superclass.
* Multilevel: subclass menjadi superclass bagi kelas lain.
* Hierarchical: beberapa subclass dari satu superclass.
* Multiple: tidak didukung lewat class, tetapi dapat dicapai menggunakan interface.
* Hybrid: gabungan dua jenis inheritance atau lebih.
* Method overriding: method di subclass menggantikan method yang sama di superclass.

Program: DataEmployee (Employee → Manager → SeniorManager, multilevel), Fruits (Fruitss → Anggur, Mangga, Jeruk, hierarchical), person (personn → Student, Teacher, hierarchical).
