// Subclass: Mahasiswa mewarisi Person
public class Mahasiswa extends Person implements Cloneable {
    private String nim;
    private double ipk;

    public Mahasiswa(String nama, int umur, String nim, double ipk) {
        super(nama, umur); // panggil constructor induk
        this.nim = nim; this.ipk = ipk;
    }
    public String getNim() { return nim; }
    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }

    @Override public void perkenalan() { // override
        super.perkenalan();
        System.out.println("   NIM " + nim + ", IPK " + ipk);
    }
    @Override public String toString() { return "Mahasiswa[" + nama + ", " + nim + ", " + ipk + "]"; }
    @Override public Mahasiswa clone() throws CloneNotSupportedException { return (Mahasiswa) super.clone(); }
}
