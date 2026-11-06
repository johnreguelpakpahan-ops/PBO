/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package JohnReguelpakpahan_41425035;

/**
 *
 * @author User
 */
import java.io.*;
public class UpperCaseConverter {
   public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"));
              BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))){
              String line;
              while ((line = br.readLine()) != null) {
              bw.write(line.toUpperCase());
              bw.newLine();
                   }
                  System.out.println("Konversi selesai!");
               } catch (IOException e) {
                      System.out.println("Terjadi error: " + e.getMessage());
               }
           }
}
