## Pertemuan 10 – Polymorphism

**Tujuan: memahami polimorfisme dan mengimplementasikannya ke dalam proyek Java.**

Konsep yang dipelajari:

* Polimorfisme berarti "banyak bentuk": class memiliki method dengan nama yang sama tetapi perilaku berbeda, dan class-class tersebut dihubungkan lewat inheritance.
* Subclass dapat menentukan perilaku uniknya sendiri sekaligus berbagi fungsionalitas dari superclass (contoh di materi: superclass Animal dengan method AnimalSound(), yang dijalankan berbeda oleh Kucing dan Harimau).
* Kode yang sama dapat dipakai untuk berbagai jenis objek, dan method yang tepat dipanggil saat runtime berdasarkan kelas objek yang sebenarnya (dynamic binding).
* Kelebihan: kode lebih mudah dipakai ulang, lebih mudah dibaca dan dipelihara, serta memudahkan penulisan kode generik.
* Kekurangan: perilaku objek bisa lebih sulit dipahami pada kode yang rumit, dan dapat menambah beban proses saat runtime.
* Perbedaan dengan inheritance: inheritance mendefinisikan kelas baru dari kelas yang sudah ada dan mewarisi atribut serta method-nya, sedangkan polimorfisme memakai nama atau antarmuka yang sama untuk tindakan yang berbeda.

Program: studi kasus cara berkembang biak hewan.

| File | Peran | Keterangan |
|------|-------|------------|
| Hewan | Superclass |	Atribut nama, Jenis, Makanan, method berkembangBiak() dan tampilkanInfo() |
| HewanOvipar | Subclass | Hewan yang bertelur, menambah atribut jumlahTelur |
| HewanVivipar | Subclass | Hewan yang melahirkan, menambah atribut lamaKehamilan |
| HewanOvovivipar | Subclass | Hewan yang melahirkan dan bertelur, menambah atribut jumlahAnak |
| HewanMain | Program utama | Menerima input pengguna lalu menampilkan informasi tiga jenis hewan |

**Polimorfisme terjadi karena ketiga subclass melakukan override pada berkembangBiak() dan tampilkanInfo(), lalu objeknya ditampung dalam variabel bertipe Hewan.**

Hewan hewan1 = new HewanOvipar(nama1, jenis1, makanan1, jumlah1);
Hewan hewan2 = new HewanVivipar(nama2, jenis2, makanan2, lamakelahiran);
Hewan hewan3 = new HewanOvovivipar(nama3, jenis3, makanan3, jumlahAnak);

hewan1.berkembangBiak();   // "Berkembang biak dengan cara bertelur."
hewan2.berkembangBiak();   // "Berkembang biak dengan cara melahirkan."
hewan3.berkembangBiak();   // "Berkembang biak dengan cara melahirkan dan bertelur."
