package id.ac.del.payment;
public class CreditCardPayment implements PaymentMethod {
    private String noKartu;
    public CreditCardPayment(String noKartu) { this.noKartu = noKartu; }
    public void bayar(double jumlah) {
        double total = jumlah + BIAYA_ADMIN + jumlah * 0.02; // + 2% biaya kartu
        System.out.println("Kartu " + noKartu + ": total dibayar " + total);
    }
}
