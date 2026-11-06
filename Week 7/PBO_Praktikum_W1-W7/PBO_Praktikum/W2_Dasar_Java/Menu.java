import java.util.Scanner;
// Menu utama untuk menjalankan semua program W2: java Menu
public class Menu {
    public static void main(String[] args) throws Exception {
        String[] nama = {"DataDiri","Kalkulator","Lingkaran","OperasiString","Latihan","GradeSystem","NumberSeries","LoginSystem","ShoppingCart","TimeConverter","KartuKredit"};
        for (int i = 0; i < nama.length; i++) System.out.println((i + 1) + ". " + nama[i]);
        System.out.print("Pilih: ");
        int p = new Scanner(System.in).nextInt();
        // jalankan main() class yang dipilih lewat reflection (biar singkat)
        Class.forName(nama[p - 1]).getMethod("main", String[].class).invoke(null, (Object) new String[0]);
    }
}
