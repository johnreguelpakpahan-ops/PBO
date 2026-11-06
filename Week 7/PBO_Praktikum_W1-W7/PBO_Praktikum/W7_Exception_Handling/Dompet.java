// W7S3: class dengan throw & throws
public class Dompet {
    private double saldo;
    public Dompet(double saldo) { this.saldo = saldo; }
    public double getSaldo() { return saldo; }
    public void belanja(String barang, double harga) throws SaldoTidakCukupException { // throws
        if (harga <= 0) throw new IllegalArgumentException("Harga harus positif");       // throw
        if (harga > saldo) throw new SaldoTidakCukupException("Saldo kurang untuk " + barang, harga - saldo);
        saldo -= harga;
        System.out.println("Beli " + barang + " Rp" + harga + ", sisa Rp" + saldo);
    }
    public static int parseHarga(String s) { return Integer.parseInt(s); } // bisa NumberFormatException
}
