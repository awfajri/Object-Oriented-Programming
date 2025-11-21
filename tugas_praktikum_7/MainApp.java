/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_7;

/**
 *
 * @auf fajri ramadhani
 */
import java.util.Scanner;
public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Daftar produk tersedia
        Produk[] daftarProduk = {
            new Produk("a001", "Buku", 3000),
            new Produk("a002", "Pensil", 4000),
            new Produk("a003", "Pulpen", 5000)
        };

        System.out.println("TOKO SERBA ADA");
        System.out.println("***************");
        System.out.print("Masukkan Item Barang: ");
        int jumlahItem = input.nextInt();
        System.out.println("***********************");

        Transaksi[] transaksi = new Transaksi[jumlahItem];

        for (int i = 0; i < jumlahItem; i++) {
            System.out.println("Data ke " + (i + 1));
            System.out.print("Masukkan Kode        : ");
            String kode = input.next();
            System.out.print("Masukkan Jumlah Beli : ");
            int jumlahBeli = input.nextInt();

            // Cari produk berdasarkan kode
            Produk produkDipilih = null;
            for (Produk p : daftarProduk) {
                if (p.getKode().equalsIgnoreCase(kode)) {
                    produkDipilih = p;
                    break;
                }
            }

            if (produkDipilih != null) {
                transaksi[i] = new Transaksi(produkDipilih, jumlahBeli);
            } else {
                System.out.println("Kode tidak ditemukan!");
                i--; // ulangi input untuk data ini
            }
        }

        // Cetak struk
        System.out.println();
        System.out.println("TOKO SERBA ADA");
        System.out.println("***************");
        System.out.println("No  Kode   Barang     Nama Barang   Harga   Jumlah Beli   Jumlah Bayar");

        int totalBayar = 0;
        for (int i = 0; i < transaksi.length; i++) {
            Transaksi t = transaksi[i];
            System.out.printf("%-3d %-6s %-10s %-12s %-7d %-12d %-12d\n",
                    (i + 1),
                    t.getProduk().getKode(),
                    "Barang",
                    t.getProduk().getNama(),
                    t.getProduk().getHarga(),
                    t.getJumlahBeli(),
                    t.getSubtotal());
            totalBayar += t.getSubtotal();
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Total Bayar%58d\n", totalBayar);

        input.close();
    }
}
