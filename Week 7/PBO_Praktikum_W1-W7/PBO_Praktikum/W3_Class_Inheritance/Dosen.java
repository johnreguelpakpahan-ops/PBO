// Subclass lain
public class Dosen extends Person {
    private String nidn;
    public Dosen(String nama, int umur, String nidn) { super(nama, umur); this.nidn = nidn; }
    @Override public void perkenalan() { super.perkenalan(); System.out.println("   Dosen, NIDN " + nidn); }
    public void mengajar() { System.out.println(nama + " sedang mengajar PBO"); }
}
