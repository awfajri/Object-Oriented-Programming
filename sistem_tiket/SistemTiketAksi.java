package sistem_tiket;

import java.util.Scanner;

// Kelas utama yang menjalankan program
public class SistemTiketAksi {
    
    // Metode statis untuk menampilkan daftar kegiatan (Fitur 1)
    private static void tampilkanKegiatan(String event, double harga) {
        System.out.printf("%-15s | Rp %,.0f%n", event, harga);
    }
    
    // Metode utama program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Data Kegiatan Statis (Simulasi Fitur 1)
        final String EVENT_A = "Konser Musik";
        final double HARGA_A = 150000.0;
        final String EVENT_B = "Pameran Seni";
        final double HARGA_B = 80000.0;
        
        // Objek untuk polimorfisme
        Tiket tiketDibeli = null; // Tipe referensi kelas dasar
        Pembeli dataPembeli;

        System.out.println("=========================================");
        System.out.println(" SISTEM PENJUALAN TIKET EVENT ");
        System.out.println("=========================================");

        // --- Input Pembeli (Fitur 2) ---
        System.out.println(">> 1. TAMBAH DATA PEMBELI");
        System.out.print("Masukkan Nama Anda : ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan No. HP    : ");
        String noHP = scanner.nextLine();
        dataPembeli = new Pembeli(nama, noHP); // Membuat objek Pembeli
        System.out.println("\n[Data Pembeli Tersimpan!]");

        // --- Pemilihan Kegiatan (Branching) ---
        int pilihanEvent = 0;
        
        // Looping untuk memastikan input yang benar
        while (pilihanEvent < 1 || pilihanEvent > 2) {
            System.out.println("\n>> 2. PILIH KEGIATAN");
            System.out.println("------------------------------------");
            System.out.println(" PILIHAN EVENT | HARGA DASAR");
            tampilkanKegiatan(EVENT_A, HARGA_A);
            tampilkanKegiatan(EVENT_B, HARGA_B);
            System.out.println("------------------------------------");
            System.out.print("Pilih Event (1: Konser, 2: Pameran): ");
            pilihanEvent = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer
            
            if (pilihanEvent < 1 || pilihanEvent > 2) {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        
        // --- Input Pembelian dan Polimorfisme (Fitur 3) ---
        System.out.println("\n>> 3. LAKUKAN PEMBELIAN TIKET");
        System.out.print("Pilih Jenis Tiket (1: Reguler, 2: VIP): ");
        int jenisTiket = scanner.nextInt();
        System.out.print("Masukkan Jumlah Tiket yang Dibeli: ");
        int jumlah = scanner.nextInt();

        String eventTerpilih = (pilihanEvent == 1) ? EVENT_A : EVENT_B;
        double hargaTerpilih = (pilihanEvent == 1) ? HARGA_A : HARGA_B;
        
        // Penerapan Polimorfisme: Objek tiketDibeli dapat merujuk ke TiketReguler atau TiketVIP
        // tergantung input dari pengguna (Branching).
        if (jenisTiket == 1) {
            tiketDibeli = new TiketReguler(eventTerpilih, hargaTerpilih, jumlah);
        } else if (jenisTiket == 2) {
            tiketDibeli = new TiketVIP(eventTerpilih, hargaTerpilih, jumlah);
        } else {
            System.out.println("[Pembelian Gagal] Jenis tiket tidak valid.");
            return;
        }

        // --- Tampilkan Hasil Transaksi ---
        tiketDibeli.tampilDetailTiket(dataPembeli);
        
        // Memanggil metode hitungTotal() yang di-override (Polimorfisme)
        System.out.println("JENIS TIKET: " + ((jenisTiket == 1) ? "REGULER" : "VIP"));
        System.out.println("TOTAL BIAYA: Rp " + String.format("%,.0f", tiketDibeli.hitungTotal()));
        System.out.println("------------------------------------");
        System.out.println("Terima kasih, " + dataPembeli.getNamaPembeli() + "!");

        scanner.close();
    }
}
