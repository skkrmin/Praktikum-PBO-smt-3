package Pertemuan2;

import java.util.Scanner;

public class Trapesium {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sisi atas = ");
        double sisiAtas = input.nextDouble();

        System.out.print("Masukkan sisi bawah = ");
        double sisiBawah = input.nextDouble();
        
        System.out.print("Masukkan tinggi = ");
        double tinggi = input.nextDouble();

        double Luas = 0.5 * (sisiAtas + sisiBawah) * tinggi;

        System.out.println("Luas Trapesium = " + Luas);

        input.close();
    }
}
