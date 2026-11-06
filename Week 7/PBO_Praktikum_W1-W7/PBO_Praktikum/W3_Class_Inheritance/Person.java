// Superclass (induk) untuk inheritance
public class Person {
    protected String nama;
    protected int umur;

    public Person() { this("Tanpa Nama", 0); }          // default constructor
    public Person(String nama, int umur) { this.nama = nama; this.umur = umur; } // parameterized

    public void perkenalan() { System.out.println("Halo, saya " + nama + ", umur " + umur); }

    @Override public String toString() { return "Person[" + nama + ", " + umur + "]"; }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person p = (Person) o;
        return umur == p.umur && nama.equals(p.nama);
    }
    @Override public int hashCode() { return nama.hashCode() * 31 + umur; }
}
