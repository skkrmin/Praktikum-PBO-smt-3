package Pertemuan3;

import java.util.Scanner;

public class BilanganTerbesar {
    public static void main (String[] args) { 
        Scanner input = new Scanner(System.in);

        System.out.print(" Masukkan Bilangan pertama: ");
        int bilangan1 = input.nextInt();

        System.out.print(" Masukkan Bilangan kedua: ");
        int bilangan2 = input.nextInt();

        if (bilangan1 > bilangan2) {
            System.out.print("Bilangan terbesar adalah = " + bilangan1);

        } else if (bilangan2 > bilangan1) {
            System.out.print(" Bilangan terbesar adalah = " + bilangan2);

        }

    input.close();
    }

}
