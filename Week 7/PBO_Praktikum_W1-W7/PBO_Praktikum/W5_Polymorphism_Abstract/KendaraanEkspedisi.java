// Abstract class: tidak bisa di-new
public abstract class KendaraanEkspedisi {
    protected String plat;
    protected int kapasitas;
    public KendaraanEkspedisi(String plat, int kapasitas) { this.plat = plat; this.kapasitas = kapasitas; }
    public void info() { System.out.println("Plat " + plat + " kapasitas " + kapasitas + "kg"); }
    public abstract void angkutBarang(); // wajib di-override subclass
    public void kirimBarang(String alamat) { System.out.println(plat + " mengantar ke " + alamat + " lewat jalur darat"); }
}
