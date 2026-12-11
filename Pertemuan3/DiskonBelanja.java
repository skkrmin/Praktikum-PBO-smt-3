package Pertemuan3;

import java.util.Scanner;

public class DiskonBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print( "Masukkan total pembelian = Rp. ");
        double totalPembelian = input.nextDouble();

        double diskon;

        if (totalPembelian >= 250000) {
        diskon = 0.30;
        
        } else if (totalPembelian >= 200000) {
            diskon = 0.15;

        } else {
            diskon = 0;
        }

        double jumlahDiskon = totalPembelian * diskon;
        double totalBayar = totalPembelian - jumlahDiskon;

        System.out.println( "=== Detail Pembelian ===");
        System.out.println("Total pembelian: Rp. " + totalPembelian);

        System.out.println("Diskon: " + (diskon * 100) + "%");
        System.out.println("Jumlah Diskon: Rp. " + jumlahDiskon);
        System.out.println("Total bayar: Rp. " + totalBayar);

    input.close();
    }    
}
