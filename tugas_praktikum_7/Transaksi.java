/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_7;

/**
 *
 * @auf fajri ramadhani
 */
public class Transaksi {
    private Produk produk;
    private int jumlahBeli;

    public Transaksi(Produk produk, int jumlahBeli) {
        this.produk = produk;
        this.jumlahBeli = jumlahBeli;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlahBeli() {
        return jumlahBeli;
    }

    public int getSubtotal() {
        return produk.getHarga() * jumlahBeli;
    }
}
