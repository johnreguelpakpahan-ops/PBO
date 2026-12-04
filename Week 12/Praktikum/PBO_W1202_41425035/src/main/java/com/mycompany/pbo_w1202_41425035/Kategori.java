/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo_w1202_41425035;

import java.util.*;

public class Kategori {
    private final String nama;
    private final int level;
    private Kategori induk;
    private final List<Kategori> subKategori = new ArrayList<>();

    public Kategori(String nama, int level) {
        if (level < 1) throw new IllegalArgumentException("Level kategori minimal 1.");
        this.nama = nama; this.level = level;
    }
    public void tambahSubKategori(Kategori anak) {
        anak.induk = this;
        subKategori.add(anak);
    }
    public String getNama() { return nama; }
    public int getLevel() { return level; }
    public Kategori getInduk() { return induk; }
    public List<Kategori> getSubKategori() { return Collections.unmodifiableList(subKategori); }
}
