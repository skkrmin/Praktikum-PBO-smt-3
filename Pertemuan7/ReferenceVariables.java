package Pertemuan7;

public class ReferenceVariables {

    static class warna {
        String warna;
    }
    static void ubahWarna(warna w) {
        w.warna = "hijau";
    }

    public static void main(String[] args) {
        warna w1 = new warna();
        w1.warna = "Biru";
        System.out.println("Warna sebelum diubah: " + w1.warna);
        ubahWarna(w1);
        System.out.println("Warna setelah diubah: " + w1.warna);
    } 
}
