// Interface: item yang bisa dipinjam
public interface Borrowable { void pinjam(String peminjam) throws ItemException; void kembali(); }
