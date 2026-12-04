/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;


public abstract class TransaksiLogistik {
    protected final String nomorResi;
    protected final String metode;
    protected final LocalDate tanggal;
    protected final double ongkos;

    protected TransaksiLogistik(String nomorResi, String metode, LocalDate tanggal, double ongkos) {
        if (ongkos < 0) throw new IllegalArgumentException("Ongkos tidak boleh negatif.");
        this.nomorResi = nomorResi; this.metode = metode; this.tanggal = tanggal; this.ongkos = ongkos;
    }
    public String getNomorResi() { return nomorResi; }
    public double getOngkos() { return ongkos; }
    public abstract String getJenisTransaksi();
}
