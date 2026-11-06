/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425035;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Bagian 3 - Integrasi String Manipulation dan Stream I/O.
 *
 * Jalankan: java TextProcessor [input.txt] [output.txt] [report.txt]
 * Jika argumen tidak diberikan, nama file default akan digunakan.
 */
public class TextProcessor {
    public static void main(String[] args) {
        String sourceFile = args.length > 0 ? args[0] : "source.txt";
        String processedFile = args.length > 1 ? args[1] : "processed.txt";
        String reportFile = args.length > 2 ? args[2] : "report.txt";

        createSampleFileIfNeeded(sourceFile);
        processTextFile(sourceFile, processedFile, reportFile);
        displayReport(reportFile);
    }

    /* Membuat file teks contoh jika file input belum tersedia. */
    public static void createSampleFileIfNeeded(String filename) {
        java.io.File file = new java.io.File(filename);
        if (file.exists()) {
            return;
        }

        String[] sampleLines = {
            "Java programming is fun and powerful.",
            "Streams and files are important concepts.",
            "Processing text helps solve problems.",
            "Strong programming skills require practice."
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : sampleLines) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File contoh dibuat: " + filename);
        } catch (IOException e) {
            System.out.println("Gagal membuat file contoh: " + e.getMessage());
        }
    }

    /* Membaca file, mengubah teks menjadi uppercase, dan menyusun laporan statistik. */
    public static void processTextFile(String inputFile, String outputFile, String reportFile) {
        int totalLines = 0;
        int totalWords = 0;
        int totalCharacters = 0;
        int totalSentences = 0;
        Map<Character, Integer> characterFrequency = new HashMap<Character, Integer>();
        Map<String, Integer> wordFrequency = new HashMap<String, Integer>();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
             BufferedWriter reportWriter = new BufferedWriter(new FileWriter(reportFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                totalLines++;

                // Konversi ke uppercase sebelum menulis ke file hasil.
                String processedLine = line.toUpperCase();
                writer.write(processedLine);
                writer.newLine();

                // Statistik dihitung dari isi teks asli.
                totalCharacters += line.length();

                // Split dengan \\s+ agar satu atau lebih whitespace dianggap pemisah.
                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    String[] words = trimmedLine.split("\\s+");
                    totalWords += words.length;

                    for (String word : words) {
                        // Normalisasi kata: huruf kecil dan tanda baca dihilangkan.
                        String cleanWord = word.toLowerCase().replaceAll("[^\\p{L}\\p{N}']", "");
                        if (!cleanWord.isEmpty()) {
                            Integer oldCount = wordFrequency.get(cleanWord);
                            wordFrequency.put(cleanWord, oldCount == null ? 1 : oldCount + 1);
                        }
                    }
                }

                // Tugas modifikasi mudah: jumlah kalimat berdasarkan tanda titik.
                totalSentences += countOccurrences(line, '.');

                // Frekuensi karakter tidak membedakan huruf besar dan kecil.
                for (int i = 0; i < line.length(); i++) {
                    char ch = Character.toLowerCase(line.charAt(i));
                    if (!Character.isWhitespace(ch)) {
                        Integer oldCount = characterFrequency.get(ch);
                        characterFrequency.put(ch, oldCount == null ? 1 : oldCount + 1);
                    }
                }
            }

            writeReport(reportWriter, totalLines, totalWords, totalCharacters,
                    totalSentences, characterFrequency, wordFrequency);

            System.out.println("Pemrosesan selesai.");
            System.out.println("Input   : " + inputFile);
            System.out.println("Output  : " + outputFile);
            System.out.println("Laporan : " + reportFile);

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat memproses file: " + e.getMessage());
        }
    }

    /* Menghitung kemunculan karakter tertentu pada sebuah baris. */
    private static int countOccurrences(String text, char target) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    /* Menuliskan ringkasan dan daftar frekuensi ke file laporan. */
    private static void writeReport(BufferedWriter writer, int lines, int words,
            int characters, int sentences, Map<Character, Integer> charFrequency,
            Map<String, Integer> wordFrequency) throws IOException {

        writer.write("=== TEXT PROCESSING REPORT ===");
        writer.newLine();
        writer.write("Total lines      : " + lines);
        writer.newLine();
        writer.write("Total words      : " + words);
        writer.newLine();
        writer.write("Total characters : " + characters);
        writer.newLine();
        writer.write("Total sentences  : " + sentences);
        writer.newLine();

        double averageWords = lines == 0 ? 0.0 : (double) words / lines;
        writer.write(String.format("Average words per line: %.2f", averageWords));
        writer.newLine();

        writer.newLine();
        writer.write("=== CHARACTER FREQUENCY ===");
        writer.newLine();
        List<Map.Entry<Character, Integer>> sortedChars =
                new ArrayList<Map.Entry<Character, Integer>>(charFrequency.entrySet());
        Collections.sort(sortedChars, new Comparator<Map.Entry<Character, Integer>>() {
            public int compare(Map.Entry<Character, Integer> a, Map.Entry<Character, Integer> b) {
                return b.getValue().compareTo(a.getValue());
            }
        });

        for (Map.Entry<Character, Integer> entry : sortedChars) {
            writer.write("'" + entry.getKey() + "' : " + entry.getValue());
            writer.newLine();
        }

        writer.newLine();
        writer.write("=== MOST FREQUENT WORDS ===");
        writer.newLine();
        List<Map.Entry<String, Integer>> sortedWords =
                new ArrayList<Map.Entry<String, Integer>>(wordFrequency.entrySet());
        Collections.sort(sortedWords, new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                int byCount = b.getValue().compareTo(a.getValue());
                return byCount != 0 ? byCount : a.getKey().compareTo(b.getKey());
            }
        });

        if (sortedWords.isEmpty()) {
            writer.write("Tidak ada kata yang ditemukan.");
            writer.newLine();
        } else {
            Map.Entry<String, Integer> mostFrequent = sortedWords.get(0);
            writer.write("Kata paling sering: " + mostFrequent.getKey()
                    + " (" + mostFrequent.getValue() + " kali)");
            writer.newLine();
            for (Map.Entry<String, Integer> entry : sortedWords) {
                writer.write(entry.getKey() + " : " + entry.getValue());
                writer.newLine();
            }
        }
    }

    /* Menampilkan isi file laporan ke terminal. */
    public static void displayReport(String reportFile) {
        System.out.println("\n=== ISI LAPORAN ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(reportFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca laporan: " + e.getMessage());
        }
    }
}

/*1. Bagaimana cara kerja HashMap untuk menghitung frekuensi karakter?
Jawaban:
HashMap bekerja dengan menyimpan data dalam bentuk pasangan key dan value. Dalam
menghitung frekuensi karakter, key digunakan untuk menyimpan karakter, sedangkan value digunakan untuk 
menyimpan jumlah kemunculan karakter tersebut. Setiap karakter yang ditemukan akan menambah nilai frekuensinya.

2. Mengapa kita menggunakan \s+ untuk split words daripada spasi biasa?
Jawaban:
Karena \\s+ digunakan untuk memisahkan teks berdasarkan satu atau lebih karakter whitespace, seperti spasi,
tab, dan baris baru. Penggunaan ini lebih fleksibel dibandingkan spasi biasa karena dapat menangani beberapa spasi berurutan 
sekaligus sehingga pemisahan kata menjadi lebih akurat.

3. Apa keuntungan menggunakan BufferedReader/BufferedWriter?
Jawaban:
BufferedReader dan BufferedWriter membantu meningkatkan efisiensi proses membaca dan menulis file karena 
menggunakan buffer untuk menyimpan data sementara. Selain itu, keduanya menyediakan method seperti readLine(), write(), dan 
newLine() sehingga proses pengolahan file menjadi lebih mudah dan praktis.
*/