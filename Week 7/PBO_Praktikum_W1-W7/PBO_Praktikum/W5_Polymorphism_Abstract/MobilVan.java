public class MobilVan extends KendaraanEkspedisi {
    public MobilVan(String p) { super(p, 500); }
    @Override public void angkutBarang() { System.out.println("Van " + plat + " mengangkut banyak paket"); }
}
