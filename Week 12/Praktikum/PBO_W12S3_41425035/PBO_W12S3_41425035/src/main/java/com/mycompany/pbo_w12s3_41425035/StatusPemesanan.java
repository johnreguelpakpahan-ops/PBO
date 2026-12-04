package com.mycompany.pbo_w12s3_41425035;

/** Status pemesanan beserta alur perpindahan yang diizinkan (state machine sederhana). */
public enum StatusPemesanan {
    SEDANG_DIKONFIRMASI, MENUNGGU_PEMBAYARAN, SEDANG_DISIAPKAN,
    SEDANG_DIKIRIM, DALAM_MASA_SEWA, SUDAH_DIKEMBALIKAN, BATAL;

    /**
     * [AUDIT] Draf AI memakai setStatus() bebas: pesanan BATAL bisa "dihidupkan" lagi atau
     * langsung loncat ke SUDAH_DIKEMBALIKAN. Alur sekarang dibatasi lewat method ini.
     */
    public boolean bolehKe(StatusPemesanan tujuan) {
        return switch (this) {
            case SEDANG_DIKONFIRMASI -> tujuan == MENUNGGU_PEMBAYARAN || tujuan == BATAL;
            case MENUNGGU_PEMBAYARAN -> tujuan == SEDANG_DISIAPKAN || tujuan == BATAL;
            case SEDANG_DISIAPKAN    -> tujuan == SEDANG_DIKIRIM || tujuan == BATAL;
            case SEDANG_DIKIRIM      -> tujuan == DALAM_MASA_SEWA;
            case DALAM_MASA_SEWA     -> tujuan == SUDAH_DIKEMBALIKAN;
            case SUDAH_DIKEMBALIKAN, BATAL -> false; // status akhir
        };
    }
}
