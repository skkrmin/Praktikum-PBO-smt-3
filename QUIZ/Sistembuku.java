package QUIZ;

public class Sistembuku {
    String Judul;
    String Penulis;
    int Tahunterbit;


public Sistembuku(String Judul, String Penulis, int Tahunterbit) {
    this.Judul = Judul;
    this.Penulis = Penulis;
    this.Tahunterbit = Tahunterbit;
}

void TampilkanInfo() {
    System.out.println(" ===== INFORMASI BUKU ===== ");
    System.out.println(" Judul Buku: " + Judul);
    System.out.println(" Nama Penulis: " + Penulis);
    System.out.println(" Tahun Terbit: " + Tahunterbit);
}

public static void main(String[] args) {
    Sistembuku buku1 = new Sistembuku("Laut bercerita", "Hendri", 2012);
    Sistembuku buku2 = new Sistembuku("Bumi Manusia", "Sulis", 2011);

    buku1.TampilkanInfo();

    buku2.TampilkanInfo();

    }
}






