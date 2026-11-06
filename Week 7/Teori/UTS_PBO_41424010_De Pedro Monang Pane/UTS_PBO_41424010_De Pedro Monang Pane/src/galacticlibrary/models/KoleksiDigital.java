package galacticlibrary.models;

public class KoleksiDigital extends Koleksi {

    // Part 3 : Encapsulation
    private int ukuranFileMB;
    private String formatFile;

    // Part 3 : Menggunakan constructor parent
    public KoleksiDigital(String judul, String penulis, int harga, int ukuranFileMB, String formatFile) {
        super(judul, penulis, harga); // Constructor parent
        this.ukuranFileMB = ukuranFileMB;
        this.formatFile = formatFile;
    }

    public int getUkuranFileMB() {
        return ukuranFileMB;
    }

    public void setUkuranFileMB(int ukuranFileMB) {
        this.ukuranFileMB = ukuranFileMB;
    }

    public String getFormatFile() {
        return formatFile;
    }

    public void setFormatFile(String formatFile) {
        this.formatFile = formatFile;
    }
    
    // Part 4 : Override
    @Override
    public void infoItem() {
        System.out.print("KoleksiDigital - " + getJudul() + " | Ukuran = " + ukuranFileMB + "MB | Format=" + formatFile);
    }
}