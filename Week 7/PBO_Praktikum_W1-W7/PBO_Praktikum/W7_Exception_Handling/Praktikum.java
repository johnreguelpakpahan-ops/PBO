// W7S2: demo exception handling (jawaban pengamatan ada di komentar)
public class Praktikum {
    // custom exception (no 9)
    static class UmurTidakValidException extends Exception {
        UmurTidakValidException(String m) { super(m); }
    }
    static void demoThrow() {
        try { throw new IllegalStateException("dilempar dari demoThrow"); }
        catch (IllegalStateException e) { System.out.println("Ditangkap di demoThrow: " + e.getMessage()); throw e; } // re-throw
    }
    static void demoThrows() throws IllegalAccessException { throw new IllegalAccessException("akses ditolak"); }
    static void cekUmur(int u) throws UmurTidakValidException { if (u < 0) throw new UmurTidakValidException("Umur negatif: " + u); }

    public static void main(String[] args) {
        // 1. Uncaught: program berhenti dengan stack trace (di-comment agar program lanjut)
        // int x = 5 / 0;

        // 2. Handling
        try { int x = 5 / 0; }
        catch (ArithmeticException ex) {
            System.out.println("2. " + ex.getMessage()); // "/ by zero"
            // ex.printStackTrace(); -> cetak jejak pemanggilan
        }
        // catch (Exception ex) juga menangkap ArithmeticException karena Exception adalah induknya

        // 3. Finally: SELALU dijalankan, ada/tidak ada exception
        try { System.out.println("3. try, args.length=" + args.length); int z = 10 / args.length; }
        catch (Exception e) { System.out.println("   catch: " + e); }
        finally { System.out.println("   finally selalu jalan"); }

        // 4. catch tidak cocok -> exception tidak tertangkap, naik ke atas (program mati)
        // try { 10 / 0 } catch (NullPointerException e) {...}  -> ArithmeticException tetap lolos
        // 5. Multiple catch: urutkan dari yang spesifik ke umum (umum dulu = compile error)
        try {
            int[] a = new int[2];
            if (args.length == 0) System.out.println(10 / args.length);
            else a[5] = 1;
        } catch (ArithmeticException e) { System.out.println("5. ArithmeticException"); }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("5. ArrayIndexOutOfBounds"); }
        catch (Exception e) { System.out.println("5. Exception umum"); }

        // 6-7. throw & re-throw
        try { demoThrow(); } catch (IllegalStateException e) { System.out.println("7. Ditangkap lagi di main: " + e.getMessage()); }
        // Jika tidak di-rethrow, main tidak akan menangkapnya.

        // 8. throws: method pemanggil wajib menangani checked exception
        try { demoThrows(); } catch (IllegalAccessException e) { System.out.println("8. " + e.getMessage()); }

        // 9. custom exception
        try { cekUmur(-5); } catch (UmurTidakValidException e) { System.out.println("9. " + e.getMessage()); }
        // Kesimpulan: try-catch-finally mencegah program crash; checked exception wajib ditangani/dideklarasikan.
    }
}
