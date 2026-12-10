package Pertemuan10;

public class HewanOvovivipar extends Hewan {
    private int jumlahAnak;

    public HewanOvovivipar(String nama, String jenis, String makanan, int jumlahAnak) {
        super(nama, jenis, makanan);
        this.jumlahAnak = jumlahAnak;
    }

    public int getJumlahAnak() {
        return jumlahAnak;
    }

    @Override
    public void berkembangBiak() {
        System.out.println( "Berkembang biak dengan cara melahirkan dan bertelur." );
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah Anak : " + jumlahAnak);
    }
}
