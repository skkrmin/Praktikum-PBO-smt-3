package Pertemuan7;

public class CallingSequence {
    public static void main(String[] args) {
        System.out.println("Program dimulai");
        pesanan1();
        System.out.println("Program selesai");
    }

    public static void pesanan1() {
        System.out.println("Pesanan 1 dimulai");
        System.out.println("Pesanan 1 adalah martabak keju");
        System.out.println("Memanggil pesanan berikutnya"); 
        pesanan2();
    }

    public static void pesanan2() {
        System.out.println("Pesanan 2 adalah martabak ketan");
        System.out.println("Memanggil pesanan berikutnya");
        pesanan3();
    }

    public static void pesanan3() {
        System.out.println("Pesanan 3 adalah martabak coklat");
        System.out.println("Pesanan 3 selesai");
    }
}
