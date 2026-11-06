
package galacticlibrary.models;

// Part 3: Membuat class turunan KoleksiCetak
public class KoleksiCetak extends Koleksi {

    // Part 3: Atribut tambahan untuk KoleksiCetak (dibuat private)
    private int jumlahHalaman;
    private int beratGram;

    // Part 3: Constructor yang memanggil constructor parent (super)
    public KoleksiCetak(String judul, String penulis, int harga, int jumlahHalaman, int beratGram) {
        super(judul, penulis, harga); // Memanggil constructor Koleksi
        this.jumlahHalaman = jumlahHalaman;
        this.beratGram = beratGram;
    }

    // Part 3: Getter dan Setter untuk atribut tambahan
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    public int getBeratGram() {
        return beratGram;
    }

    public void setBeratGram(int beratGram) {
        this.beratGram = beratGram;
    }

    // Part 4: Override method infoItem() untuk menampilkan format yang berbeda
    // Ini adalah inti dari Polymorphism.
    @Override
    public void infoItem() {
        System.out.print("KoleksiCetak - " + getJudul() + " | Halaman=" + jumlahHalaman + " | Berat=" + beratGram + "g");
    }
}