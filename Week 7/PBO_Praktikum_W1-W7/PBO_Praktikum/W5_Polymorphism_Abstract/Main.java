// Driver: overloading, overriding, abstract, array polimorfik
public class Main {
    public static void main(String[] args) {
        MesinTarif m = new MesinTarif();
        System.out.println("Ongkir dasar    : " + m.hitungOngkir(2.5));
        System.out.println("Ongkir asuransi : " + m.hitungOngkir(2.5, 1000000));
        System.out.println("Ongkir kilat    : " + m.hitungOngkir(2.5, true));

        // KendaraanEkspedisi k = new KendaraanEkspedisi("B-00", 1); // ERROR: abstract class tidak bisa di-new

        KendaraanEkspedisi k1 = new MotorKurir("BK 1 A");
        KendaraanEkspedisi k2 = new KurirDrone("DRN-01");
        k1.kirimBarang("Gedung Graha Lt. 5"); // jalur darat
        k2.kirimBarang("Gedung Graha Lt. 5"); // jalur udara (runtime polymorphism)

        KendaraanEkspedisi[] armada = { k1, k2, new MobilVan("BK 2 B"), new TrukBox("BK 3 C") };
        for (KendaraanEkspedisi k : armada) { k.info(); k.angkutBarang(); } // satu loop, banyak perilaku
    }
}
