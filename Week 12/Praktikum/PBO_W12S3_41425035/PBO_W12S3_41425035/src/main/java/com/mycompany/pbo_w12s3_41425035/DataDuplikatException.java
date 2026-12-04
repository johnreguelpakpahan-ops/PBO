package com.mycompany.pbo_w12s3_41425035;

/** Dilempar saat data yang harus unik (nama item, nomor resi) didaftarkan dua kali. */
public class DataDuplikatException extends ToysRentException {
    private static final long serialVersionUID = 1L;
    public DataDuplikatException(String pesan) { super(pesan); }
}
