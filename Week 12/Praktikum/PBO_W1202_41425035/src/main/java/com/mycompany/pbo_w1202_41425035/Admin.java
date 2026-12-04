/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;


public class Admin extends Pengguna {
    public Admin(String nama, String email, LocalDate lahir, String ktp, String telepon) {
        super(nama, email, lahir, ktp, telepon);
    }
    @Override public String getPeran() { return "Admin"; }

    public void konfirmasi(Pemesanan pemesanan) {
        pemesanan.setStatus(StatusPemesanan.MENUNGGU_PEMBAYARAN);
    }
}
