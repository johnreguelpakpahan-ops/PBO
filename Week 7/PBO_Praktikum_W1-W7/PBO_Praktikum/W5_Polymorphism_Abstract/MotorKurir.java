public class MotorKurir extends KendaraanEkspedisi {
    public MotorKurir(String p) { super(p, 20); }
    @Override public void angkutBarang() { System.out.println("Motor " + plat + " mengangkut paket kecil"); }
}
