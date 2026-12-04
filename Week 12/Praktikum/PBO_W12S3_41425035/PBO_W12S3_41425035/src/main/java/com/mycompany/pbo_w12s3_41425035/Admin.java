package com.mycompany.pbo_w12s3_41425035;

import java.time.LocalDate;

/** Pengguna dengan peran admin (inheritance dari Pengguna). */
public class Admin extends Pengguna {
    public Admin(String nama, String email, LocalDate lahir, String ktp, String telepon) {
        super(nama, email, lahir, ktp, telepon);
    }
    @Override public String getPeran() { return "Admin"; }

    /** Admin mengonfirmasi ketersediaan; hanya sah bila pesanan masih SEDANG_DIKONFIRMASI. */
    public void konfirmasi(Pemesanan pemesanan) throws StatusTidakValidException {
        pemesanan.ubahStatus(StatusPemesanan.MENUNGGU_PEMBAYARAN);
    }
}
