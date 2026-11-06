// Gaya prosedural: data dan fungsi terpisah
public class Prosedural {
    static String[] nama = new String[3];
    static int[] umur = new int[3];

    static void tambahPasien(int i, String n, int u) { nama[i] = n; umur[i] = u; }
    static void cetakLaporan() {
        System.out.println("== Laporan (Prosedural) ==");
        for (int i = 0; i < nama.length; i++)
            System.out.println((i + 1) + ". " + nama[i] + " (" + umur[i] + " th)");
    }
    public static void main(String[] args) {
        tambahPasien(0, "Budi", 20);
        tambahPasien(1, "Sari", 22);
        tambahPasien(2, "Joko", 25);
        cetakLaporan();
    }
}
