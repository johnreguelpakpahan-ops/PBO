/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425035;


import java.util.HashMap;
import java.util.Map;

public class MostFrequentWord {

    // Method untuk mencari kata yang paling sering muncul
    public static void findMostFrequentWord(String text) {

        // Mengubah semua huruf menjadi huruf kecil
        text = text.toLowerCase();

        // Memisahkan teks menjadi beberapa kata
        String[] words = text.split("\\s+");

        // HashMap menyimpan kata dan jumlah kemunculannya
        HashMap<String, Integer> frequency = new HashMap<>();

        // Menghitung frekuensi setiap kata
        for (String word : words) {

            // Menghilangkan tanda baca
            word = word.replaceAll("[^a-z]", "");

            if (!word.isEmpty()) {
                frequency.put(
                    word,
                    frequency.getOrDefault(word, 0) + 1
                );
            }
        }

        String mostFrequent = "";
        int highest = 0;

        // Mencari kata dengan jumlah kemunculan tertinggi
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {

            if (entry.getValue() > highest) {
                highest = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        // Menampilkan hasil
        System.out.println("Kata paling sering muncul: " + mostFrequent);
        System.out.println("Jumlah kemunculan: " + highest);
    }

    public static void main(String[] args) {

        String text = "Java adalah bahasa pemrograman. "
                    + "Java mudah dipelajari. "
                    + "Saya suka belajar Java.";

        findMostFrequentWord(text);
    }
}
