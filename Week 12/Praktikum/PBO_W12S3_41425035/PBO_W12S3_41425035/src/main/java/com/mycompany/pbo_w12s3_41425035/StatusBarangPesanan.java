package com.mycompany.pbo_w12s3_41425035;
/** Master status tiap barang di dalam pemesanan (disimpan sebagai enum agar nilainya terkontrol). */
public enum StatusBarangPesanan {
    SEDANG_DIKONFIRMASI, SEDANG_DISIAPKAN, SEDANG_DIKIRIM,
    DALAM_MASA_SEWA, SUDAH_DIKEMBALIKAN, BATAL
}
