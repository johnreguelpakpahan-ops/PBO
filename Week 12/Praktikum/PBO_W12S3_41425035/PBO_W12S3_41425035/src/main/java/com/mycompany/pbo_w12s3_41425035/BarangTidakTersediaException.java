package com.mycompany.pbo_w12s3_41425035;

/** Dilempar saat barang yang dipesan sedang disewa/diperbaiki sehingga tidak bisa dipesan. */
public class BarangTidakTersediaException extends ToysRentException {
    private static final long serialVersionUID = 1L;
    public BarangTidakTersediaException(String pesan) { super(pesan); }
}
