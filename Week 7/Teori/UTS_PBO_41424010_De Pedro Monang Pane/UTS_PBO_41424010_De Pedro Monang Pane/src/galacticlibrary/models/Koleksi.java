package galacticlibrary.models;

public class Koleksi extends ItemPerpustakaan {

    // Part 3: Atribut dibuat private untuk enkapsulasi
    private String judul;
    private String penulis;
    private int harga;

    // Part 2 & 3: Constructor untuk inisialisasi atribut
    public Koleksi(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }
    
    // Part 4: Bukti implementasi Overloading (Constructor Overloading)
    // Constructor tanpa parameter sebagai contoh overloading.
    public Koleksi() {
        this.judul = "Unknown";
        this.penulis = "Unknown";
        this.harga = 0;
    }

    // Part 3: Getter dan Setter untuk setiap atribut (Encapsulation)
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Part 2: Method displayInfo() yang di-override sebagai toString()
    // untuk output yang sesuai dengan contoh.
    @Override
    public String toString() {
        return "Koleksi{judul='" + judul + "', penulis='" + penulis + "', harga=" + harga + "}";
    }

    // Part 4: Implementasi abstract method dari ItemPerpustakaan
    // Method ini akan di-override lagi oleh class turunannya.
    @Override
    public void infoItem() {
        System.out.println("Info generik: " + this.toString());
    }
}