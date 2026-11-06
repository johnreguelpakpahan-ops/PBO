import java.util.ArrayList;
import java.util.Scanner;
// Proyek gabungan: class, inheritance, abstract, interface, polymorphism, exception
public class Main {
    static ArrayList<Item> daftar = new ArrayList<>();
    public static void main(String[] args) {
        daftar.add(new Buku("B01", "Pemrograman Java"));
        daftar.add(new Buku("B02", "Struktur Data"));
        daftar.add(new Majalah("M01", "Tempo"));
        Scanner in = new Scanner(System.in);
        int p;
        do {
            System.out.println("\n1.Lihat 2.Pinjam 3.Kembalikan 4.Keluar");
            System.out.print("Pilih: ");
            p = Integer.parseInt(in.nextLine());
            try {
                if (p == 1) for (Item i : daftar) System.out.println(i);
                else if (p == 2) {
                    System.out.print("Kode: "); Item i = cari(in.nextLine());
                    System.out.print("Peminjam: "); i.pinjam(in.nextLine());
                    System.out.println("Berhasil, maks " + i.maxHari() + " hari");
                } else if (p == 3) {
                    System.out.print("Kode: "); Item i = cari(in.nextLine());
                    System.out.print("Lama pinjam (hari): "); int h = Integer.parseInt(in.nextLine());
                    i.kembali();
                    System.out.println("Dikembalikan. Denda: Rp" + i.hitungDenda(h));
                }
            } catch (ItemException e) {
                System.out.println("Gagal: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka");
            }
        } while (p != 4);
    }
    static Item cari(String kode) throws ItemException {
        for (Item i : daftar) if (i.getKode().equalsIgnoreCase(kode)) return i;
        throw new ItemException("Kode " + kode + " tidak ditemukan");
    }
}
