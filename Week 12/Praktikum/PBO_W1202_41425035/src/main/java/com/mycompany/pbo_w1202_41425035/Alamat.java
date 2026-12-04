/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;


public class Alamat {
    private final String nama, jalan, nomorRumah, kota, kodePos;

    public Alamat(String nama, String jalan, String nomorRumah, String kota, String kodePos) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama alamat wajib diisi.");
        this.nama = nama; this.jalan = jalan; this.nomorRumah = nomorRumah;
        this.kota = kota; this.kodePos = kodePos;
    }
    public String getNama() { return nama; }
    @Override public String toString() {
        return nama + ": " + jalan + " No. " + nomorRumah + ", " + kota + " " + kodePos;
    }
}
