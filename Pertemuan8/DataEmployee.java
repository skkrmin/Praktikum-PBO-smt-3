package Pertemuan8;

class Employee {
    String nama;
    int gaji;

    void TampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: " + gaji);
    }
}
class Manager extends Employee  {
    void MengaturTim() {
        System.out.println("Tugas: Mengatur tim");
    }
}

class SeniorManager extends Manager {
    void MengelolaPerusahaan() {
        System.out.println("Tugas: Mengelola perusahaan");
    }
}

public class DataEmployee {
    public static void main(String[] args) {
        SeniorManager sm = new SeniorManager();
        sm.nama = "Kamal";
        sm.gaji = 20000000;

        sm.TampilkanData();
        sm.MengaturTim();
        sm.MengelolaPerusahaan();
    }
}
