import java.util.Scanner;
// Praktek 2: kalkulator + modulus + pangkat
public class Kalkulator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Angka 1: "); int a = in.nextInt();
        System.out.print("Angka 2: "); int b = in.nextInt();
        System.out.println("Tambah : " + (a + b));
        System.out.println("Kurang : " + (a - b));
        System.out.println("Kali   : " + (a * b));
        if (b == 0) System.out.println("Bagi   : error, pembagi 0!");
        else {
            System.out.println("Bagi   : " + (double) a / b); // casting supaya ada desimal
            System.out.println("Sisa   : " + (a % b));
        }
        System.out.println("Pangkat: " + Math.pow(a, b));
    }
}
