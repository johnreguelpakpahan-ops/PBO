// Menjalankan versi OOP dan membandingkan dengan prosedural
public class OOP {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa("Budi", 1);
        Mahasiswa m2 = new Mahasiswa("Sari", 3);
        m1.belajar();
        m2.belajar();
        m1.naikSemester();
        m1.belajar();
        System.out.println("--- Prosedural ---");
        Prosedural.main(args);
    }
}
