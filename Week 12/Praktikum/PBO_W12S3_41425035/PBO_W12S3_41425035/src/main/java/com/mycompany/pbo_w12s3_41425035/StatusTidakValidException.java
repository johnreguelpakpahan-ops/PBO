package com.mycompany.pbo_w12s3_41425035;

/** Dilempar saat suatu operasi/perpindahan status melanggar alur status pemesanan. */
public class StatusTidakValidException extends ToysRentException {
    private static final long serialVersionUID = 1L;
    public StatusTidakValidException(String pesan) { super(pesan); }
}
