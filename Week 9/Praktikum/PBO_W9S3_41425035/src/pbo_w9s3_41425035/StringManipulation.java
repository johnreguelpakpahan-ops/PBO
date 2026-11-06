/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425035;

import java.util.Arrays;

/*
 * Bagian 1 - String Manipulation
 * Contoh operasi dasar String, pencarian, pemisahan kata, dan StringBuilder.
 */
public class StringManipulation {
    public static void main(String[] args) {
        String text = "Hello World! Welcome to Java Programming";

        System.out.println("=== BASIC STRING OPERATIONS ===");
        System.out.println("Original : " + text);
        System.out.println("Length   : " + text.length());
        System.out.println("Trimmed  : " + text.trim());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

        System.out.println("\n=== SUBSTRING AND INDEXING ===");
        System.out.println("Character at index 5: " + text.charAt(5));
        System.out.println("Substring (12-19): " + text.substring(12, 19));
        System.out.println("Index of 'World': " + text.indexOf("World"));
        System.out.println("Last index of 'o': " + text.lastIndexOf('o'));

        System.out.println("\n=== REPLACEMENT AND COMPARISON ===");
        System.out.println("Replace: " + text.replace("Java", "Python"));
        System.out.println("Equals original: " + text.equals("Hello World! Welcome to Java Programming"));
        System.out.println("Contains 'Programming': " + text.contains("Programming"));
        System.out.println("Starts with 'Hello': " + text.startsWith("Hello"));
        System.out.println("Ends with 'Programming': " + text.endsWith("Programming"));

        System.out.println("\n=== SPLIT AND JOIN ===");
        String[] words = text.split("\\s+");
        System.out.println("Jumlah kata: " + words.length);
        System.out.println("Kata-kata: " + Arrays.toString(words));

        System.out.println("\nKata dengan panjang lebih dari 4 karakter:");
        for (String word : words) {
            // Hilangkan tanda baca di tepi kata sebelum memeriksa panjangnya.
            String cleanWord = word.replaceAll("^[^A-Za-z]+|[^A-Za-z]+$", "");
            if (cleanWord.length() > 4) {
                System.out.println(cleanWord);
            }
        }

        System.out.println("\nKata Java: " + extractJavaWord(text));
        System.out.println("Jumlah huruf vokal: " + countVowels(text));

        System.out.println("\n=== STRING BUILDER ===");
        StringBuilder builder = new StringBuilder();
        builder.append("Java");
        builder.append(" is");
        builder.append(" powerful");
        builder.insert(0, "Learning ");
        System.out.println("Hasil append/insert: " + builder);
        System.out.println("Reversed: " + builder.reverse());
    }

    /*
     * Mengambil kata Java jika kata tersebut ditemukan sebagai satu kata.
     * Mengembalikan pesan jika kata tidak ditemukan.
     */
    public static String extractJavaWord(String input) {
        for (String word : input.split("\\s+")) {
            String cleanWord = word.replaceAll("^[^A-Za-z]+|[^A-Za-z]+$", "");
            if (cleanWord.equals("Java")) {
                return cleanWord;
            }
        }
        return "Kata Java tidak ditemukan";
    }

    /* Menghitung huruf vokal a, i, u, e, o tanpa membedakan kapital. */
    public static int countVowels(String input) {
        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            char ch = Character.toLowerCase(input.charAt(i));
            if ("aiueo".indexOf(ch) >= 0) {
                count++;
            }
        }
        return count;
    }
}
/*1. Mengapa startsWith("Hello") mengembalikan false?
Jawaban:
Karena method startsWith() digunakan untuk memeriksa apakah sebuah string diawali
dengan teks tertentu.Jika teks tidak diawali dengan kata "Hello", maka hasilnya adalah false. 
Method ini juga membedakan huruf besar dan kecil (case-sensitive).

2. Apa perbedaan antara String dan StringBuilder?
Jawaban:
String bersifat immutable, artinya nilai di dalamnya tidak dapat diubah setelah objek dibuat.
Sementara itu, StringBuilder bersifat mutable, sehingga isi teks dapat diubah, ditambahkan, atau dihapus
tanpa harus membuat objek baru. StringBuilder lebih cocok digunakan untuk manipulasi teks yang sering dilakukan.

3. Bagaimana cara mengambil hanya kata "Java" dari string tersebut?
Jawaban:
Cara mengambil kata "Java" dapat menggunakan method split() untuk memisahkan kalimat menjadi beberapa kata, 
kemudian menggunakan perulangan untuk mencari kata yang sama dengan "Java". Selain itu, dapat menggunakan method substring() jika indeks
kata sudah diketahui.
*/