package pertemuan12.Soal2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Motor");
        System.out.println("2. Mobil");
        System.out.println("3. Bus");

        while (true) {
            try {
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = sc.nextInt();

                if (pilihan < 1 || pilihan > 3) {
                    throw new IllegalArgumentException("Pilihan kendaraan tidak valid.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = sc.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                Kendaraan k;
                if (pilihan == 1) {
                    k = new motor();
                } else if (pilihan == 2) {
                    k = new mobil();
                } else {
                    k = new Bus();
                }

                int total = k.hitungBiaya(jam);

                System.out.println();
                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + k.jenisKendaraan);
                System.out.println("Tarif per jam : Rp" + k.tarif);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);
                System.out.println();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }
            System.out.println("Silakan masukkan kembali data.");
        }

        sc.close();
    }
}

