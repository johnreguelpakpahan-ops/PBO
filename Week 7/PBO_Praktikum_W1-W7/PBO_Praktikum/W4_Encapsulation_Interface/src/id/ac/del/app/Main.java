package id.ac.del.app;
import id.ac.del.bank.Rekening;
import id.ac.del.payment.*;
import id.ac.del.akademik.StudentGrade;
import id.ac.del.smarthome.*;
import id.ac.del.rental.*;
// Driver semua praktikum minggu 4
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Rekening ---");
        Rekening r = new Rekening("123", 100000);
        r.setor(50000); r.setor(-1); r.tarik(500000); r.tarik(30000);
        System.out.println("Saldo akhir: " + r.getSaldo());

        System.out.println("--- Pembayaran ---");
        PaymentMethod[] pm = { new EWalletPayment(100000), new CreditCardPayment("4111-xxxx") };
        for (PaymentMethod p : pm) p.bayar(50000);

        System.out.println("--- Student Grade ---");
        StudentGrade s = new StudentGrade("11424001", "Budi");
        s.setKuis(80); s.setUts(90); s.setUts(150);
        s.cetakLaporan();

        System.out.println("--- Smart Home ---");
        SmartLamp lampu = new SmartLamp(); SmartAC ac = new SmartAC();
        lampu.connectToWifi("DelNet", "192.168.1.5"); // error karena masih mati
        lampu.turnOn(); lampu.connectToWifi("DelNet", "192.168.1.5"); lampu.turnOff();
        ac.turnOn(); ac.connectToWifi("DelNet", "192.168.1.6"); ac.turnOff();

        System.out.println("--- Rental ---");
        VehicleRental v = new VehicleRental("BK 1234 DEL", 250000);
        v.setRentalDays(-7); v.setRentalDays(7);
        System.out.println("Tanpa diskon : " + v.getTotalCost(null));
        System.out.println("Member       : " + v.getTotalCost(new MemberDiscount()));
        System.out.println("Flash sale   : " + v.getTotalCost(new FlashSaleDiscount()));
        System.out.println("Corporate    : " + v.getTotalCost(new CorporateDiscount()));
    }
}
