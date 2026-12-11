package Pertemuan10;

import java.util.Scanner;

public class HewanMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== HEWAN OVIPAR ===== ");
        System.out.print("Masukkan nama hewan: ");
        String nama1 = input.nextLine();

        System.out.print("Jenis Hewan: ");
        String jenis1 = input.nextLine();

        System.out.print("Makanan Hewan: ");
        String makanan1 = input.nextLine();

        System.out.print("Jumlah Telur: ");
        int jumlah1 = input.nextInt();
        input.nextLine();
        
        Hewan hewan1 = new HewanOvipar(nama1, jenis1, makanan1, jumlah1);

        System.out.println("\n===== HEWAN VIVIPAR ===== ");
        System.out.print("Masukkan nama hewan: ");
        String nama2 = input.nextLine();

        System.out.print("Jenis Hewan: ");
        String jenis2 = input.nextLine();

        System.out.print("Makanan Hewan: ");
        String makanan2 = input.nextLine();

        System.out.print("Lama Kelahiran: ");
        int lamakelahiran = input.nextInt();
        input.nextLine();

        Hewan hewan2 = new HewanVivipar(nama2, jenis2, makanan2, lamakelahiran);

        System.out.println("\n===== HEWAN OVOVIVIPAR ===== ");
        System.out.print("Masukkan nama hewan: ");
        String nama3 = input.nextLine();

        System.out.print("Jenis Hewan: ");
        String jenis3 = input.nextLine();

        System.out.print("Makanan Hewan: ");
        String makanan3 = input.nextLine();

        System.out.print("Jumlah Anak: ");
        int jumlahAnak = input.nextInt();
        input.nextLine();

        Hewan hewan3 = new HewanOvovivipar(nama3, jenis3, makanan3, jumlahAnak);

        System.out.println("\nMacam-macam cara hewan berkembang biak.");
        // Menampilkan informasi hewan 1
        System.out.println("\n===== HEWAN OVIPAR =====");
        hewan1.tampilkanInfo();
        hewan1.berkembangBiak();

        // Menampilkan informasi hewan 2
        System.out.println("\n===== HEWAN VIVIPAR =====");
        hewan2.tampilkanInfo();
        hewan2.berkembangBiak();

        // Menampilkan informasi hewan 3
        System.out.println("\n===== HEWAN OVOVIVIPAR =====");
        hewan3.tampilkanInfo();
        hewan3.berkembangBiak();

    input.close();
    }  
}
