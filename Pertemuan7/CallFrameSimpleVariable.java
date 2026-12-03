package Pertemuan7;

public class CallFrameSimpleVariable {
    public static int umur (int x) {
        int y = x + 10;
        return y;
    }
    public static void main(String[] args) {
        int a = 20;
        int b = umur(a);
        System.out.println("Nilai a = " + a);
        System.out.println("Nilai b = " + b);
    }   
}
