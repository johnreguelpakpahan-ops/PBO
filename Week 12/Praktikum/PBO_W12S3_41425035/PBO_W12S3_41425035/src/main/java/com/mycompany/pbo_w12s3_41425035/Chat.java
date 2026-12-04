package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDateTime;
import java.util.Objects;

/** Satu pesan antara anggota dan admin; immutable (semua atribut final). */
public class Chat {
    private final Pengguna pengirim;
    private final String konten;
    private final LocalDateTime waktu;

    public Chat(Pengguna pengirim, String konten) {
        // [AUDIT] Pengirim null sebelumnya lolos dan baru meledak (NPE) saat chat ditampilkan/disimpan.
        this.pengirim = Objects.requireNonNull(pengirim, "Pengirim chat wajib ada.");
        if (konten == null || konten.isBlank()) throw new IllegalArgumentException("Pesan tidak boleh kosong.");
        this.konten = konten;
        this.waktu = LocalDateTime.now();
    }
    public Pengguna getPengirim() { return pengirim; }
    public String getKonten() { return konten; }
    public LocalDateTime getWaktu() { return waktu; }
}
