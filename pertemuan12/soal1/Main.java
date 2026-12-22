package pertemuan12.soal1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan: ");

        try {
            int pilihan = input.nextInt();
            hewan Hewan;

            if (pilihan == 1) {
                Hewan = new kucing();
                System.out.println("Hewan yang dipilih: Kucing");
                System.out.print("Suara Hewan: ");
                Hewan.suara();
            } else if (pilihan == 2) {
                Hewan = new anjing();
                System.out.println("Hewan yang dipilih: Anjing");
                System.out.println("Suara Hewan: ");
                Hewan.suara();
            } else {
                System.out.println("Pilihan Hewan tidak tersedia");
            }
        } catch (InputMismatchException e) {
            System.out.println("Terjadi Kesalahan!");
            System.out.println("Input harus berupa angka");
        } 
        input.close();
    }        
}
    
