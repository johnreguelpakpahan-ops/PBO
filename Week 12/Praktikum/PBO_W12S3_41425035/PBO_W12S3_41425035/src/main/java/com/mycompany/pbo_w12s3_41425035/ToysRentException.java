package com.mycompany.pbo_w12s3_41425035;

/**
 * Induk semua exception bisnis ToysRent (checked exception).
 * Dengan satu induk, pemanggil boleh menangkap semuanya sekaligus,
 * atau menangkap subclass tertentu untuk penanganan yang berbeda.
 */
public class ToysRentException extends Exception {
    private static final long serialVersionUID = 1L;
    public ToysRentException(String pesan) { super(pesan); }
}
