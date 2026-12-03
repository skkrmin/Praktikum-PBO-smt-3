package Pertemuan8;

class personn {
    String nama;
    int umur;

    void tampilData() {
        System.out.println(" Nama: " + nama);
        System.out.println(" Umur: " + umur);
    }
}
class Student extends personn {
    void belajar() {
        System.out.println(" Status: Mahasiswa Aktif");
    }
}

class Teacher extends personn {
    void mengajar() {
        System.out.println(" Status: Aktif mengajar");
    }
}

public class person {
    public static void main(String[] args) {
        Student s = new Student();
        s.nama = "Andi";
        s.umur = 19;

        s.tampilData();
        s.belajar();

        System.out.println();

        Teacher t = new Teacher();
        t.nama = "Marsilah";
        t.umur = 32;

        t.tampilData();
        t.mengajar();
    }
}
