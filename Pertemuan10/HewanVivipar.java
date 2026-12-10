package Pertemuan10;

public class HewanVivipar extends Hewan {
    private int lamaKehamilan;

    public HewanVivipar(String nama, String jenis, String makanan, int lamaKehamilan) {
        super(nama, jenis, makanan);
        this.lamaKehamilan = lamaKehamilan;
    }

    public int getLamaKehamilan() {
        return lamaKehamilan;
    }

    @Override 
    public void berkembangBiak() {
        System.out.println("Berkembang biak dengan cara melahirkan.");
    }

    @Override 
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Lama Kehamilan: " + lamaKehamilan + " hari");
    } 
}
