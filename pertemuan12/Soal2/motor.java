package pertemuan12.Soal2;

class motor extends Kendaraan {
    public motor() {
        jenisKendaraan = "Motor";
        tarif = 2000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
