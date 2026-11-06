package pbo_w9s3_41425035;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */

public class CountSentences {

    // Method untuk menghitung jumlah kalimat berdasarkan tanda titik
    public static int countSentences(String text) {
        int count = 0;

        // Memeriksa setiap karakter dalam teks
        for (int i = 0; i < text.length(); i++) {

            // Jika menemukan tanda titik, jumlah kalimat bertambah
            if (text.charAt(i) == '.') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String text = "Saya belajar Java. Java sangat menarik. "
                    + "Saya ingin menjadi programmer.";

        int result = countSentences(text);

        System.out.println("Isi teks: " + text);
        System.out.println("Jumlah kalimat: " + result);
    }
}
