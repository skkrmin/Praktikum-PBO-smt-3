## Pertemuan 07 – Memory Management

**Tujuan: memahami pengelolaan memori pada Java dan menerapkannya dalam program.** 

Konsep yang dipelajari:

* Alokasi memori: call stack (runtime stack) untuk informasi method yang sedang berjalan, dan heap untuk informasi static (class dan interface) serta objek.
* Call frame (activation record) berisi alamat kembali, parameter formal, variabel lokal, dan nilai kembali.
* Calling sequence: call frame di-push saat method dipanggil dan di-pop saat method selesai.
* Variabel sederhana (primitif) disimpan langsung di call frame, sedangkan variabel referensi di call frame menunjuk ke objek di heap yang dibuat dengan new.
* Memory deallocation: call frame otomatis hilang saat method selesai, dan objek tanpa referensi dibersihkan oleh garbage collection.
* Variabel dan method static milik kelas dan dipakai bersama oleh semua objek.

Program: CallFrameSimpleVariable (variabel sederhana), CallingSequence (urutan pemanggilan method), ReferenceVariables (variabel referensi).
