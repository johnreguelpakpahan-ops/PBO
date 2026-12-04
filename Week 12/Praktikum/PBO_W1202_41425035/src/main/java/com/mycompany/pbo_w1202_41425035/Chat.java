/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;
import java.time.LocalDateTime;


public class Chat {
    private final Pengguna pengirim;
    private final String konten;
    private final LocalDateTime waktu;

    public Chat(Pengguna pengirim, String konten) {
        if (konten == null || konten.isBlank()) throw new IllegalArgumentException("Pesan tidak boleh kosong.");
        this.pengirim = pengirim; this.konten = konten; this.waktu = LocalDateTime.now();
    }
    public Pengguna getPengirim() { return pengirim; }
    public String getKonten() { return konten; }
    public LocalDateTime getWaktu() { return waktu; }
}
