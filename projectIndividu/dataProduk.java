package projectIndividu;

public class dataProduk { //Atribut dengan access modifier private
    private String namaProduk; 
    private int harga;
    private String masaAktif;
    
    public dataProduk() {
        this.namaProduk = ""; // Memberikan nilai awal berupa String kosong untuk namaProduk.
        this.harga = 0; // Memberikan nilai awal 0 untuk harga.
        this.masaAktif = ""; // Memberikan nilai awal berupa String kosong untuk masaAktif.
    }

    // Getter
    public String getNamaProduk() { // Getter untuk mengambil nilai atribut namaProduk.
        return namaProduk;
    }

    public int getHarga() { 
        return harga;
    }

    public String getMasaAktif() {
        return masaAktif;
    }

    // Setter
    public void setNamaProduk(String namaProduk) { // Setter untuk mengubah nilai atribut namaProduk.
        this.namaProduk = namaProduk;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setMasaAktif(String masaAktif) {
        this.masaAktif = masaAktif;
    }

    public void tampilkanInformasi() {
        System.out.println("Informasi Produk");
    }
}
