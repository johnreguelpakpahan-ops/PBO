/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425035;

class Kotak{
int isi;
Kotak(int v ){isi = v;}
}
public class main {
    static void ubah(Kotak k , int n){
      k.isi = k.isi + n;
      k = new Kotak(99);
      n = 0;
      
    }
    public static void main(String[] args){
        Kotak x = new Kotak(5);
        Kotak Y = x;
        int n=3;
        ubah(x,n);
        System.out.println(x.isi+" "+Y.isi+" "+n);
        System.out.println(x==Y);
        Kotak z = new Kotak(8);
        System.out.println(z == new Kotak(8));
    }
    
    
}
