package pertemuan12.Soal2;

class Bus extends Kendaraan {
    public Bus() {
        jenisKendaraan = "Bus";
        tarif = 10000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
