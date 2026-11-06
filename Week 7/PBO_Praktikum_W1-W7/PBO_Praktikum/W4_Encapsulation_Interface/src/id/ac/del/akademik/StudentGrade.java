package id.ac.del.akademik;
// Latihan 1: nilai mahasiswa, NIM & nama read-only, gradeHuruf otomatis
public class StudentGrade {
    private final String nim, nama;
    private double kuis, uts;
    private String gradeHuruf = "E";
    public StudentGrade(String nim, String nama) { this.nim = nim; this.nama = nama; }
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public double getKuis() { return kuis; }
    public double getUts() { return uts; }
    public String getGradeHuruf() { return gradeHuruf; }
    public void setKuis(double v) { if (valid(v)) { kuis = v; hitungGrade(); } }
    public void setUts(double v) { if (valid(v)) { uts = v; hitungGrade(); } }
    private boolean valid(double v) {
        if (v < 0.0 || v > 100.0) { System.out.println("Error: nilai harus 0.0 - 100.0 (ditolak: " + v + ")"); return false; }
        return true;
    }
    public double nilaiAkhir() { return 0.4 * kuis + 0.6 * uts; }
    private void hitungGrade() {
        double n = nilaiAkhir();
        gradeHuruf = n >= 85 ? "A" : n >= 70 ? "B" : n >= 55 ? "C" : n >= 40 ? "D" : "E";
    }
    public void cetakLaporan() {
        System.out.println("NIM: " + nim + " | Nama: " + nama + " | Kuis: " + kuis + " | UTS: " + uts
                + " | Akhir: " + nilaiAkhir() + " | Grade: " + gradeHuruf);
    }
}
