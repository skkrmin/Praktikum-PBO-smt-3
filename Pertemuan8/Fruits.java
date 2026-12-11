package Pertemuan8;

class Fruitss {
    String warna;

    void tampilWarna() {
        System.out.println("Warna:" + warna);
    }
} 
class Anggur extends Fruitss {
    void rasa() {
        System.out.println("Buah Anggur");
        System.out.println("Rasa: Asam manis");
    }
}
class Mangga extends Fruitss {
    void rasa() {
        System.out.println("Buah Mangga");
        System.out.println("Rasa: Manis");
    }
}
class Jeruk extends Fruitss {
    void rasa() {
        System.out.println("Buah Jeruk");
        System.out.println("Rasa: Manis kecut");
    }
}

public class Fruits {
    public static void main(String[] args) {
        Anggur a = new Anggur();
        a.warna = "Ungu";
        a.tampilWarna();
        a.rasa();

        System.out.println();

        Mangga m = new Mangga();
        m.warna = "Hijau";
        m.tampilWarna();
        m.rasa();

        System.out.println();

        Jeruk j = new Jeruk();
        j.warna = "Orange";
        j.tampilWarna();
        j.rasa();

        System.out.println();
    }
}

