public class TrukBox extends KendaraanEkspedisi {
    public TrukBox(String p) { super(p, 3000); }
    @Override public void angkutBarang() { System.out.println("Truk " + plat + " mengangkut barang besar"); }
}
