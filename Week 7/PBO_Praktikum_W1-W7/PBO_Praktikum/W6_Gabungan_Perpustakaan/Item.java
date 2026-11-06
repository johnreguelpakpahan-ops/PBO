// Abstract class induk (enkapsulasi + abstraksi)
public abstract class Item implements Borrowable {
    private final String kode;
    private final String judul;
    private String peminjam = null;
    public Item(String kode, String judul) { this.kode = kode; this.judul = judul; }
    public String getKode() { return kode; }
    public String getJudul() { return judul; }
    public boolean isDipinjam() { return peminjam != null; }
    public abstract int maxHari();      // beda tiap jenis item
    public abstract double dendaPerHari();
    public void pinjam(String p) throws ItemException {
        if (isDipinjam()) throw new ItemException(judul + " sedang dipinjam " + peminjam);
        peminjam = p;
    }
    public void kembali() { peminjam = null; }
    public double hitungDenda(int hariPinjam) { return Math.max(0, hariPinjam - maxHari()) * dendaPerHari(); }
    @Override public String toString() { return kode + " - " + judul + (isDipinjam() ? " [dipinjam " + peminjam + "]" : " [tersedia]"); }
}
