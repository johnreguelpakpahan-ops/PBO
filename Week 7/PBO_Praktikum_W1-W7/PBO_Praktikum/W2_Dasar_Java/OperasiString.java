import java.util.Scanner;
// Praktek 4: analisis string
public class OperasiString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama lengkap: "); String s = in.nextLine();
        System.out.println("Panjang      : " + s.length());
        System.out.println("Huruf pertama: " + (s.isEmpty() ? "-" : s.charAt(0)));
        System.out.println("Ada spasi?   : " + s.contains(" "));
        System.out.println("Jumlah spasi : " + (s.length() - s.replace(" ", "").length()));
    }
}
