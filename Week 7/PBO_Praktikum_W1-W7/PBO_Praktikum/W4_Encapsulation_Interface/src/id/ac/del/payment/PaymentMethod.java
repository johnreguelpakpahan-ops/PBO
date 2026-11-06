package id.ac.del.payment;
// Praktek 2: interface pembayaran
public interface PaymentMethod {
    double BIAYA_ADMIN = 2500; // konstanta (otomatis public static final)
    void bayar(double jumlah);
}
