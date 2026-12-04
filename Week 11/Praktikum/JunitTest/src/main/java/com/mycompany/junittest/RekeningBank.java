/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.junittest;


//public class RekeningBank {
//    private int saldo;
//
//    public RekeningBank(int saldoAwal) {
//        this.saldo = saldoAwal;
//    }
//
//    public void setor(int jumlah) {
//        int saldoSementara = this.saldo;
//        try {
//            Thread.sleep(1);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//        this.saldo = saldoSementara + jumlah;
//    }
//
//    public void tarik(int jumlah) {
//        if (this.saldo >= jumlah) {
//            int saldoSementara = this.saldo;
//            try {
//                Thread.sleep(1);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//            this.saldo = saldoSementara - jumlah;
//        }
//    }
//
//    public int getSaldo() {
//        return saldo;
//    }
//}

public class RekeningBank {
    private int saldo;

    public RekeningBank(int saldoAwal) {
        this.saldo = saldoAwal;
    }

    public synchronized void setor(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0");
        }
        int saldoSementara = this.saldo;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldoSementara + jumlah;
        notifyAll();
    }

    public synchronized void tarikDenganTunggu(int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }
        
        while (this.saldo < jumlah) {
            wait();
        }
        
        this.saldo -= jumlah;
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}