// Driver: class, objek, constructor, anonymous object, clone, Object methods, inheritance
public class Main {
    public static void main(String[] args) throws Exception {
        Person kosong = new Person();                       // default constructor
        Person p1 = new Person("Andi", 20);                 // parameterized
        Mahasiswa m1 = new Mahasiswa("Budi", 21, "11424001", 3.5);
        Dosen d1 = new Dosen("Bu Cynthia", 40, "0123456");
        kosong.perkenalan(); p1.perkenalan(); m1.perkenalan(); d1.perkenalan(); d1.mengajar();

        // inisialisasi lewat setter
        m1.setIpk(3.8);
        System.out.println("IPK baru: " + m1.getIpk());

        // referensi induk menyimpan objek anak
        Person[] orang = { p1, m1, d1 };
        for (Person o : orang) o.perkenalan();

        // anonymous object
        new Person("Anonim", 99).perkenalan();

        // Object methods
        System.out.println(m1);                             // toString
        Person p2 = new Person("Andi", 20);
        System.out.println("p1.equals(p2)? " + p1.equals(p2) + " | p1==p2? " + (p1 == p2));
        System.out.println("hashCode sama? " + (p1.hashCode() == p2.hashCode()));
        System.out.println("getClass: " + m1.getClass().getName());

        // clone
        Mahasiswa salinan = m1.clone();
        salinan.setIpk(2.0);
        System.out.println("Asli: " + m1 + " | Salinan: " + salinan);

        // instanceof
        System.out.println("m1 instanceof Person? " + (m1 instanceof Person));
    }
}
