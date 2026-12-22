package pertemuan12.Soal2;

class mobil extends Kendaraan {
    public mobil() {
        jenisKendaraan = "Mobil";
        tarif = 5000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    } 
}
