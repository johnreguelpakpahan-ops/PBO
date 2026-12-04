package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;

/** Class abstrak: induk dari Anggota dan Admin (inheritance + polymorphism lewat getPeran()). */
public abstract class Pengguna {
    protected String namaLengkap;
    protected String email;
    protected LocalDate tanggalLahir;
    protected String noKtp;
    protected String noTelepon;

    public Pengguna(String namaLengkap, String email, LocalDate tanggalLahir,
                    String noKtp, String noTelepon) {
        // [AUDIT] Draf AI tidak memvalidasi input sama sekali; sekarang data wajib diperiksa.
        if (namaLengkap == null || namaLengkap.isBlank())
            throw new IllegalArgumentException("Nama lengkap wajib diisi.");
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))
            throw new IllegalArgumentException("Format email tidak valid: " + email);
        if (tanggalLahir == null || tanggalLahir.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Tanggal lahir tidak valid.");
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
