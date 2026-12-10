package Pertemuan10;

public class Hewan {
    private String nama;
    private String Jenis;
    private String Makanan;

    public Hewan(String nama, String jenis, String makanan) {
        this.nama = nama;
        this.Jenis = jenis;
        this.Makanan = makanan;
    }

    protected String getNama() {
        return nama;
    }

    protected String getJenis() {
        return Jenis;
    }

    protected String getMakanan() {
        return Makanan;
    }

    public void berkembangBiak() {
        System.out.println(" Macam-macam cara hewan berkembang biak. ");
    }

    public void tampilkanInfo() {
        System.out.println("Nama Hewan  : " + nama);
        System.out.println("Jenis       : " + Jenis);
        System.out.println("Makanan     : " + Makanan);
    }
}

