import java.util.Scanner;
// Praktek 1: data diri + casting (semua input via Scanner)
public class DataDiri {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama: "); String nama = in.nextLine();
        System.out.print("Umur: "); int umur = in.nextInt();
        System.out.print("Tinggi (cm): "); double tinggi = in.nextDouble();
        System.out.print("Mahasiswa aktif (true/false): "); boolean aktif = in.nextBoolean();
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur);
        System.out.println("Tinggi : " + tinggi + " (asli double)");
        System.out.println("Tinggi : " + (int) tinggi + " (casting int, desimal hilang)");
        System.out.println("Status : " + (aktif ? "Aktif" : "Tidak aktif"));
    }
}
