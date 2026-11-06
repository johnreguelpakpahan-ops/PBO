public class KurirDrone extends KendaraanEkspedisi {
    public KurirDrone(String p) { super(p, 5); }
    @Override public void angkutBarang() { System.out.println("Drone " + plat + " mengangkut paket ringan"); }
    @Override public void kirimBarang(String alamat) { System.out.println(plat + " mengantar ke " + alamat + " lewat jalur udara"); } // override
}
