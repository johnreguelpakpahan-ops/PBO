/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uts_pbo_41425035_johnreguelpakpahan;

/**
 *
 * @author User
 */

class Anggota{
String Nim;
String Nama;
int maxPinjam; 


public Anggota(String Nim,String Nama,int maxPinjam){
    this.Nim=Nim;
    this.Nama=Nama;
    this.maxPinjam=maxPinjam;
     
}



public int JumlahPinjam(int JumlahPinjam){
    return JumlahPinjam;
}
public int MaxPinjam(int MaxPinjam){
     if(MaxPinjam>0){
    return MaxPinjam; }
    return 0;
}
public String Nama(String Nama){
    return Nama;
}
public String getNim(String Nim){
    return Nim;
}
public boolean   bisaMeminjam(int JumlahPinjam,int MaxPinjam){
        
     return JumlahPinjam <= MaxPinjam;

        
}
public void catatPinjam(int Max_hari,int TarifE,int TarifM){
    System.out.println(" E1 - Multimeter (Elektronik)");
    System.out.println(" M11 - Obeng (Mekanik)");
    System.out.println(" Elektronik 5 hari :"+ Max_hari * TarifE);
    System.out.println(" Mekanik 5 hari :"+ Max_hari * TarifM);
}
}



abstract class Alat{
private String nama;
private String kode;
boolean isTersedia;
 
public Alat(String nama,String kode){
    this.nama=nama;
    this.kode=kode;
}
public String getkode(String kode){
    return kode;
}
public String getnama(String nama){
    return nama;
}
public boolean getIstersedia(boolean isTersedia){
    return isTersedia;
}
public boolean setTersedia(boolean isTersedia){
     isTersedia=true;
    return isTersedia;
    
}
public abstract double biayaSewa(int hari);
public abstract String jenis();
public String info(String kode,String nama){
    
    System.out.println(kode+"-"+nama+"-("+jenis()+")");
    return null;
}

}
class AlatElektoronik extends Alat{
 
 public AlatElektoronik(){
     super ("Elektronik","E1");
    
 }
    
    @Override
    public String jenis(){
        String Jenis = "Elektronik";
        return Jenis;    
    }
    @Override
    public double biayaSewa(int hari ) {
        
        int biaya;
        if(hari < 8){ biaya =  hari * 2000;
                System.out.println("->"+biaya);}else{ biaya =  hari * 2000+ 2000;       
                System.out.println("->"+biaya+"Servis MultiMeter tiap 30 hari");}
     return 0;
    }  
}
class AlatMekanik extends Alat{
 
 public AlatMekanik(){
     super ("Mekanik","M1");
    
 }
    
    @Override
    public String jenis(){
        String Jenis = "Mekanik";
        return Jenis;    
    }

    @Override
    public double biayaSewa(int hari ) {
        int biaya =  hari * 1750+750;
        System.out.println("->"+biaya+"Servis osiloskop tiap 30 hari");
        return 0;
    }
}
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Anggota h = new Anggota("41425035","John Reguel Pakpahan",4);

     h.catatPinjam(5,2000,1750);
     h. bisaMeminjam(4,4);
        
     Alat Am= new AlatMekanik();
     Alat Ae= new AlatElektoronik();
        Am.info("E1","Elektronik"); Am.biayaSewa(7);
        Am.info("E2","Elektronik"); Am.biayaSewa(9);
        Ae.info("M1","Mekanik"); Ae.biayaSewa(7);
    }
    
}
