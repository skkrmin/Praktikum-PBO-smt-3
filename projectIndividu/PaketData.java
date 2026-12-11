package projectIndividu;

class PaketData extends dataProduk {
    public PaketData() {
        super(); // Memanggil constructor dari kelas induk
    }

    public void TampilPaketData() {
        System.out.println("\n===== PAKET DATA ===== ");
            System.out.println(" 1. Paket Data 3GB - Rp. 12.000 (Masa Aktif: 5 hari) ");
            System.out.println(" 2. Paket Data 7GB - Rp. 20.000 (Masa Aktif: 10 hari) ");
            System.out.println(" 3. Paket Data 20GB - Rp. 52.000 (Masa Aktif: 30 hari) ");
            System.out.println(" 4. Paket Data 50GB - Rp. 102.000 (Masa Aktif: 30 hari) ");
    }

    // Memilih paket data
    public void PilihPaketData(int pilihan) {
        switch (pilihan) {
            case 1:
                setNamaProduk("Paket Data 3GB");
                setHarga(12000);
                setMasaAktif("5 hari");
                break;

            case 2:
                setNamaProduk("Paket Data 7GB");
                setHarga(20000);
                setMasaAktif("10 hari");
                break;

            case 3:
                setNamaProduk("Paket Data 20GB");
                setHarga(52000);
                setMasaAktif("30 hari");
                break;

            case 4:
                setNamaProduk("Paket Data 50GB");
                setHarga(102000);
                setMasaAktif("30 hari");
                break;

            default:
                setNamaProduk(null);
                System.out.println("Pilihan paket data tidak tersedia");
        }
    }

    @Override
    public void tampilkanInformasi() {
    System.out.println("\n===== INFORMASI PRODUK =====");
        System.out.println("Nama Produk: " + getNamaProduk());
        System.out.println("Harga: Rp. " + getHarga());
        System.out.println("Masa Aktif: " + getMasaAktif());
    }
}
