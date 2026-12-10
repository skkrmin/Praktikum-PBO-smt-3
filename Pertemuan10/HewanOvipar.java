package Pertemuan10;

public class HewanOvipar extends Hewan {
    private int jumlahTelur;

    public HewanOvipar(String nama, String jenis, String makanan, int jumlahTelur) {
        super(nama, jenis, makanan);
        this.jumlahTelur = jumlahTelur;
    }

    public int getJumlahTelur() {
        return jumlahTelur;
    }

    @Override
    public void berkembangBiak() {
        System.out.println("Berkembang biak dengan cara bertelur.");
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah Telur: " + jumlahTelur);
    }
} 
