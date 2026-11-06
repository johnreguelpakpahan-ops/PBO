package id.ac.del.payment;
public class EWalletPayment implements PaymentMethod {
    private double saldo;
    public EWalletPayment(double saldo) { this.saldo = saldo; }
    public void bayar(double jumlah) {
        double total = jumlah + BIAYA_ADMIN;
        if (total > saldo) System.out.println("E-Wallet: saldo tidak cukup (butuh " + total + ")");
        else { saldo -= total; System.out.println("E-Wallet: bayar " + jumlah + " + admin " + BIAYA_ADMIN + ". Sisa " + saldo); }
    }
}
