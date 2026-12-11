public class Soal2 {
    public static void main(String[] args) {
        // 1. Pembagian bilangan bulat dengan nol
        try {
            int hasil = 15 / 0;
            System.out.println(hasil);
        } catch (ArithmeticException e) {
            System.out.println("1. " + e.getClass().getSimpleName());
        }

        // 2. Mengakses method dari variabel null
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (NullPointerException e) {
            System.out.println("2. " + e.getClass().getSimpleName());
        }

        // 3. Mengubah teks yang bukan angka menjadi integer
        try {
            int nilai = Integer.parseInt("sepuluh");
            System.out.println(nilai);
        } catch (NumberFormatException e) {
            System.out.println("3. " + e.getClass().getSimpleName());
        }

        // 4. Mengakses indeks array di luar batas
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. " + e.getClass().getSimpleName());
        }
    }
}

