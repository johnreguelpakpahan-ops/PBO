/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.time.LocalDate;
import java.util.*;


public class Anggota extends Pengguna {
    private int poin;
    private final Map<String, Alamat> daftarAlamat = new LinkedHashMap<>();

    public Anggota(String nama, String email, LocalDate lahir, String ktp, String telepon) {
        super(nama, email, lahir, ktp, telepon);
        this.poin = 0;
    }

    @Override public String getPeran() { return "Anggota"; }

    public int getPoin() { return poin; }
    public void tambahPoin(int jumlah) {
        if (jumlah < 0) throw new IllegalArgumentException("Poin tidak boleh negatif.");
        poin += jumlah;
    }

    /** Level ditentukan berdasarkan batas minimum poin yang disimpan pada master level. */
    public LevelKeanggotaan getLevel() {
        if (poin >= LevelKeanggotaan.GOLD.getMinimumPoin()) return LevelKeanggotaan.GOLD;
        if (poin >= LevelKeanggotaan.SILVER.getMinimumPoin()) return LevelKeanggotaan.SILVER;
        return LevelKeanggotaan.BRONZE;
    }

    public void tambahAlamat(Alamat alamat) {
        daftarAlamat.put(alamat.getNama(), alamat); // Nama alamat bersifat unik untuk seorang anggota.
    }
    public Alamat getAlamat(String nama) {
        Alamat alamat = daftarAlamat.get(nama);
        if (alamat == null) throw new IllegalArgumentException("Alamat tidak ditemukan: " + nama);
        return alamat;
    }
    public Collection<Alamat> getDaftarAlamat() {
        return Collections.unmodifiableCollection(daftarAlamat.values());
    }
}
