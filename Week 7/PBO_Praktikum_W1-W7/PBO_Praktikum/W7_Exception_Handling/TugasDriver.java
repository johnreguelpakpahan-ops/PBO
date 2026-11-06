// W7S3 driver: try, catch, finally, throw, throws, custom exception
public class TugasDriver {
    public static void main(String[] args) {
        Dompet d = new Dompet(50000);
        String[][] belanja = { {"Kopi", "15000"}, {"Laptop", "5000000"}, {"Buku", "abc"}, {"Gratis", "-1"} };
        for (String[] b : belanja) {
            try {
                d.belanja(b[0], Dompet.parseHarga(b[1]));
            } catch (SaldoTidakCukupException e) {
                System.out.println("Gagal: " + e.getMessage() + " (kurang Rp" + e.getKurang() + ")");
            } catch (NumberFormatException e) {
                System.out.println("Harga bukan angka: " + b[1]);
            } catch (IllegalArgumentException e) {
                System.out.println("Input salah: " + e.getMessage());
            } finally {
                System.out.println("-- transaksi " + b[0] + " selesai --");
            }
        }
    }
}
