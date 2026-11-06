package id.ac.del.bank;
// Praktek 1: enkapsulasi rekening
public class Rekening {
    private String noRekening;
    private double saldo;
    public Rekening(String no, double saldoAwal) { this.noRekening = no; this.saldo = saldoAwal < 0 ? 0 : saldoAwal; }
    public String getNoRekening() { return noRekening; }
    public double getSaldo() { return saldo; }
    public void setor(double jumlah) {
        if (jumlah <= 0) { System.out.println("Gagal: setoran harus positif"); return; }
        saldo += jumlah; System.out.println("Setor " + jumlah + " berhasil. Saldo: " + saldo);
    }
    public void tarik(double jumlah) {
        if (jumlah <= 0) { System.out.println("Gagal: jumlah harus positif"); return; }
        if (jumlah > saldo) { System.out.println("Gagal: saldo tidak cukup"); return; }
        saldo -= jumlah; System.out.println("Tarik " + jumlah + " berhasil. Saldo: " + saldo);
    }
}
