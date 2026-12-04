package com.mycompany.pbo_w12s3_41425035;

/** Dilempar saat anggota yang belum pernah menyewa barang mencoba memberi review. */
public class ReviewTidakValidException extends ToysRentException {
    private static final long serialVersionUID = 1L;
    public ReviewTidakValidException(String pesan) { super(pesan); }
}
