package projectIndividu;

import java.util.Scanner;

public class PenjualanPulsaData {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

    System.out.print(" Masukkan nomor HP: ");
    String NomorHP = input.nextLine();

    while (NomorHP.length() > 15) {
    System.out.println(" Nomor HP tidak valid ");
    System.out.print(" Masukkan Nomor HP kembali = ");
    NomorHP = input.nextLine();
    }

    System.out.println(" Produk: ");
    System.out.println(" 1. Pulsa ");
    System.out.println(" 2. Paket Data ");
    System.out.print("Pilih Produk: ");
    int JenisProduk = input.nextInt();

    //variabel parent class
    dataProduk produk = null;

    String masaAktif = "-"; // nilai awal masa aktif

    switch (JenisProduk) {
            case 1:
                pulsa Pulsa = new pulsa();

                Pulsa.tampilPulsa();

                System.out.print(" Pilih pulsa: ");
                int PilihanPulsa = input.nextInt();

                Pulsa.PilihPulsa(PilihanPulsa);

                if (Pulsa.getNamaProduk() == null) {
                input.close();
                return;
                }

                produk = Pulsa;
                break;
            
            case 2:
                PaketData paket = new PaketData();

                paket.TampilPaketData();

                System.out.print(" Pilih Paket: ");
                int PilihanPaket = input.nextInt();

                paket.PilihPaketData(PilihanPaket);

                if (paket.getNamaProduk() == null) {
                input.close();
                return;
                }

                produk = paket;
                masaAktif = paket.getMasaAktif();

                break;

                default:
                    System.out.println(" Pilihan tidak valid ");
                    input.close();
                    return;
    }

    produk.tampilkanInformasi();

    System.out.print("\nMasukkan jumlah: "); 
        int jumlah = input.nextInt();
        if (jumlah <= 0) { 
            System.out.println(" Jumlah harus lebih dari 0.");

        } else { 
            int Total = Hasilpenjualan.HitungTotal(produk.getHarga(), jumlah);
            Hasilpenjualan.TampilHasilPenjualan(NomorHP, produk.getNamaProduk(), produk.getHarga(), jumlah, masaAktif, Total 
            );
        }
        input.close();
        
        }
}


