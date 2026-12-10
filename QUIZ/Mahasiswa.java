package QUIZ;

public class Mahasiswa {
    private String Nim;
    private String nama;
    private double Nilaitugas;
    private double NilaiUTS;
    private double NilaiUAS;  


public Mahasiswa(String Nim, String nama, double Nilaitugas, double NilaiUTS, double NilaiUAS) {
    this.Nim = Nim;
    this.nama = nama;
    this.Nilaitugas = Nilaitugas;
    this.NilaiUTS = NilaiUTS;
    this.NilaiUAS = NilaiUAS;
}

public String getNim() { 
        return Nim;
    }

    public String getnama() { 
        return nama;
    }

    public double getNilaitugas() {
        return Nilaitugas;
    }

    public double getNilaiUTS() { 
        return NilaiUTS;
    }

    public double getNilaiUAS() { 
        return NilaiUAS;
    }

    public void setNilaitugas(double Nilaitugas) {
        if (Nilaitugas <= 100);
        System.out.println(" Nilai Tidak Valid ");
    } 

    public void setNilaiUTS(double NilaiUTS) {
        if (Nilaitugas <= 100);
        System.out.println(" Nilai Tidak Valid ");
    }

    public void setNilaiUAS(double NilaiUAS) {
        if(Nilaitugas <= 100);
        System.out.println(" Nilai Tidak Valid ");
    }

public double HitungnilaiAkhir() {
    return (Nilaitugas * 0.30) + (NilaiUTS * 0.30) + (NilaiUAS * 0.40);
    }
    
}