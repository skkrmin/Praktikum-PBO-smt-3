package projectIndividu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PenjualanPulsaData {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

    //Membuat objek riwayat transaksi
    RiwayatTransaksi riwayat = new RiwayatTransaksi();

try {
    System.out.print(" Masukkan nomor HP: ");
    String NomorHP = input.nextLine();

    while (NomorHP.length() > 15) {
    System.out.println(" Nomor HP tidak valid ");
    System.out.print(" Masukkan Nomor HP kembali = ");
    NomorHP = input.nextLine();
    }

    // Membuat objek subclass
    pulsa Pulsa = new pulsa();
    PaketData paket = new PaketData();

    // Membuat objek parent class
    dataProduk produk;

    String masaAktif = "-"; // nilai awal masa aktif

    int JenisProduk = 0;

    while (true) {
        try {
            System.out.println(" Produk: ");
            System.out.println(" 1. Pulsa ");
            System.out.println(" 2. Paket Data ");
            System.out.print("Pilih Produk: ");
            JenisProduk = input.nextInt();

            if (JenisProduk == 1 || JenisProduk == 2) {
            break;
            } else {
            System.out.println(" Pilihan tidak tersedia!");
            }

        } catch (InputMismatchException e) {
        System.out.println("Input harus berupa angka!");
        input.nextLine();
    }
}
    if (JenisProduk == 1) {
        Pulsa.tampilPulsa();

        int PilihanPulsa = 0;

        while (true) {
            try {
                System.out.print(" Pilih pulsa: ");
                PilihanPulsa = input.nextInt();

                Pulsa.PilihPulsa(PilihanPulsa);

                if (PilihanPulsa >= 1 && PilihanPulsa <= 4) {
                    break;
                } else {
                    System.out.println(" Pilihan pulsa tidak tersedia!");
                }

            } catch (InputMismatchException e) {
                        System.out.println("Input harus berupa angka!");
                        input.nextLine();
                    }
            }

            Pulsa.PilihPulsa(PilihanPulsa);
            produk = Pulsa;

    } else {
        paket.TampilPaketData();

        int PilihanPaket = 0;

        while (true) {
            try {
                System.out.print(" Pilih Paket: ");
                PilihanPaket = input.nextInt();

                if (PilihanPaket >= 1 && PilihanPaket <= 4) {
                    break;
                } else {
                    System.out.println(" Pilihan paket tidak tersedia!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                input.nextLine();
            }
        }

        paket.PilihPaketData(PilihanPaket);
        produk = paket;
        masaAktif = paket.getMasaAktif();
    }

    produk.tampilkanInformasi();

    int jumlah = 0;

    while (true) {
        try {
            System.out.print("\nMasukkan jumlah: "); 
            jumlah = input.nextInt();

            if (jumlah > 0) {
                break;
            } else {
                System.out.println("Jumlah harus lebih dari 0.");
            } 

        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
            input.nextLine();
        }
    }
    
    int Total = Hasilpenjualan.HitungTotal(produk.getHarga(), jumlah);
    Hasilpenjualan.TampilHasilPenjualan(NomorHP, produk.getNamaProduk(), produk.getHarga(), jumlah, masaAktif, Total 
    );

    //Menyimpan transaksi ke riwayat transaksi
    String transaksi = "Nomor HP: " + NomorHP
        + " | Produk: " + produk.getNamaProduk()
        + " | Harga: Rp" + produk.getHarga()
        + " | Jumlah: " + jumlah
        + " | Total: Rp" + Total;

    riwayat.tambahTransaksi(transaksi);
    riwayat.tampilkanRiwayat();

} finally {
            input.close();
            System.out.println("===== Program selesai =====");
        }
    }
    
}





