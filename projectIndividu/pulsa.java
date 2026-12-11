package projectIndividu;

class pulsa extends dataProduk {

    public pulsa() {
        super(); // Memanggil constructor dari kelas induk
    }

    public void tampilPulsa() {
        System.out.println("\n===== PULSA ===== " );
            System.out.println(" 1. Pulsa 10000 - Rp. 12.000 ");
            System.out.println(" 2. Pulsa 25000 - Rp. 27.000 ");
            System.out.println(" 3. Pulsa 50000 - Rp. 52.000 ");
            System.out.println(" 4. Pulsa 100000 - Rp. 102.000 ");
    }

    // Memilih pulsa
    public void PilihPulsa(int pilihan) {
        switch (pilihan) {
            case 1:
                setNamaProduk("Pulsa 10000");
                setHarga(12000);
                break;

            case 2:
                setNamaProduk("Pulsa 25000");
                setHarga(27000);
                break;

            case 3:
                setNamaProduk("Pulsa 50000");
                setHarga(52000);
                break;

            case 4:
                setNamaProduk("Pulsa 100000");
                setHarga(102000);
                break;

            default:
                setNamaProduk(null);
                System.out.println("Pilihan pulsa tidak tersedia");
        }
    }

    @Override
    public void tampilkanInformasi() {
        System.out.println("\n===== INFORMASI PRODUK =====");
        System.out.println("Nama Produk: " + getNamaProduk());
        System.out.println("Harga: Rp. " + getHarga());
    }
}
