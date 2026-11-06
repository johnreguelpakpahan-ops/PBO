// Gaya OOP: data + method dibungkus dalam satu class
public class Mahasiswa {
    String nama;
    int semester;

    Mahasiswa(String nama, int semester) { this.nama = nama; this.semester = semester; }

    void belajar() { System.out.println(nama + " (smt " + semester + "): Siap ngoding!"); }
    void naikSemester() { semester++; }
}
