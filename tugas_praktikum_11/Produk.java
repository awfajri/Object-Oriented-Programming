/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_11;

/**
 *
 * @awfajri
 */
public class Produk {

    // Fields (private untuk enkapsulasi)
    private int id;
    private String namaProduk;
    private String kategori;
    private int harga;
    private int stok;

    // Constructor (untuk membuat objek baru)
    public Produk(int id, String namaProduk, String kategori, int harga, int stok) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // 3. Getters (Untuk MEMBACA data)
    public int getId() {
        return id;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Setters (untuk mengubah data)
    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}
