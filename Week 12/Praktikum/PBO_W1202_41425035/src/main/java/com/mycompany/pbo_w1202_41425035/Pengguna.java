/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;


public abstract class Pengguna {
    protected String namaLengkap;
    protected String email;
    protected LocalDate tanggalLahir;
    protected String noKtp;
    protected String noTelepon;

    public Pengguna(String namaLengkap, String email, LocalDate tanggalLahir,
                    String noKtp, String noTelepon) {
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.tanggalLahir = tanggalLahir;
        this.noKtp = noKtp;
        this.noTelepon = noTelepon;
    }

    public String getNamaLengkap() { return namaLengkap; }
    public String getEmail() { return email; }
    public abstract String getPeran(); // Diimplementasikan berbeda oleh Anggota dan Admin.
}
