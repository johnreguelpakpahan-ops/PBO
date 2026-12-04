package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;
import java.util.*;

/** Pengguna penyewa; menyimpan poin (penentu level) dan beberapa alamat dengan nama unik. */
public class Anggota extends Pengguna {
    private int poin;
    private final Map<String, Alamat> daftarAlamat = new LinkedHashMap<>();

    public Anggota(String nama, String email, LocalDate lahir, String ktp, String telepon) {
        super(nama, email, lahir, ktp, telepon);
        this.poin = 0;
    }

    @Override public String getPeran() { return "Anggota"; }

    // [AUDIT] poin += jumlah bukan operasi atomik; dua thread bisa saling menimpa. Dibuat synchronized.
    public synchronized int getPoin() { return poin; }
    public synchronized void tambahPoin(int jumlah) {
        if (jumlah < 0) throw new IllegalArgumentException("Poin tidak boleh negatif.");
        poin += jumlah;
    }

    /** Level ditentukan berdasarkan batas minimum poin yang disimpan pada master level. */
    public synchronized LevelKeanggotaan getLevel() {
        if (poin >= LevelKeanggotaan.GOLD.getMinimumPoin()) return LevelKeanggotaan.GOLD;
        if (poin >= LevelKeanggotaan.SILVER.getMinimumPoin()) return LevelKeanggotaan.SILVER;
        return LevelKeanggotaan.BRONZE;
    }

    public void tambahAlamat(Alamat alamat) {
        Objects.requireNonNull(alamat, "Alamat wajib diisi.");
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
