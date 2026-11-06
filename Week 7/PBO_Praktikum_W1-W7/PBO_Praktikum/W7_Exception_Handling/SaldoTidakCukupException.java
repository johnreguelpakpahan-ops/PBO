// W7S3: exception buatan sendiri
public class SaldoTidakCukupException extends Exception {
    private final double kurang;
    public SaldoTidakCukupException(String pesan, double kurang) { super(pesan); this.kurang = kurang; }
    public double getKurang() { return kurang; }
}
