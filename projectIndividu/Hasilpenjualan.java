package projectIndividu;

public class Hasilpenjualan {
    static int HitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    static void TampilHasilPenjualan(String NomorHP, String Produk, int harga, int jumlah, String MasaAktif, int Total) {
        System.out.println(" ===== TRANSAKSI ===== ");
        System.out.println(" Nomor HP: " + NomorHP);
        System.out.println(" Produk: " + Produk);
        System.out.println(" Harga: " + harga);
        System.out.println(" Jumlah: " + jumlah);
    
    if (!MasaAktif.equals("-")) { //memeriksa apakah masa aktif produk bukan tanda -.
        System.out.println(" Masa aktif = " + MasaAktif);
    }

        System.out.println(" Total: Rp." + Total);
    } 
}
