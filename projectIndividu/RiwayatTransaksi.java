package projectIndividu;

import java.util.ArrayList;

public class RiwayatTransaksi {
    private ArrayList<String> daftarTransaksi = new ArrayList<>();

    // Menambahkan transaksi ke ArrayList
    public void tambahTransaksi(String transaksi) {
        daftarTransaksi.add(transaksi);
    }

    // Menampilkan riwayat transaksi
    public void tampilkanRiwayat() {
        System.out.println("\n===== RIWAYAT TRANSAKSI =====");
    
        for (int i = 0; i < daftarTransaksi.size(); i++) {
            System.out.println((i + 1) + ". "
                + daftarTransaksi.get(i));
        }

        System.out.println("Jumlah transaksi: "
                + daftarTransaksi.size());
    }
}

