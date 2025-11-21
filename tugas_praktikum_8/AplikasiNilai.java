package tugas_praktikum_8;

import java.util.ArrayList;
import java.util.Scanner;
import java.text.DecimalFormat;

/**
 * @author Auf Fajri Ramadhani
 */
public class AplikasiNilai {
    // ArrayList untuk menyimpan objek DataNilai
    private static ArrayList<DataNilai> daftarDataNilai = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    private static DecimalFormat df = new DecimalFormat("#.##");

    public static void main(String[] args) {
        int pilihanMenu;
        
        do {
            tampilkanMenu();
            pilihanMenu = input.nextInt();
            input.nextLine(); // Membersihkan buffer

            // Branching (Percabangan) untuk menu
            switch (pilihanMenu) {
                case 1:
                    simpanData();
                    break;
                case 2:
                    tampilkanData();
                    break;
                case 3:
                    hapusData();
                    break;
                case 4:
                    System.out.println("Terima kasih! Program ditutup.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihanMenu != 4);
    }

    // Metode untuk menampilkan menu utama
    private static void tampilkanMenu() {
        System.out.println("\n===== APLIKASI NILAI MAHASISWA =====");
        System.out.println("1. Simpan Data");
        System.out.println("2. Tampilkan Data");
        System.out.println("3. Hapus Data");
        System.out.println("4. Keluar");
        System.out.print("Pilih menu (1-4): ");
    }

    // Metode untuk "Simpan" (Menambah data ke ArrayList)
    private static void simpanData() {
        System.out.println("\n--- Input Data Nilai ---");
        System.out.print("Masukkan NIM           : ");
        String nim = input.nextLine();
        System.out.print("Masukkan Nama          : ");
        String nama = input.nextLine();
        System.out.print("Nilai 1 (10%)          : ");
        double n1 = input.nextDouble();
        System.out.print("Nilai 2 (15%)          : ");
        double n2 = input.nextDouble();
        System.out.print("Nilai 3 - UTS (25%)    : ");
        double uts = input.nextDouble();
        System.out.print("Nilai 4 (15%)          : ");
        double n4 = input.nextDouble();
        System.out.print("Nilai 5 (35%)          : ");
        double n5 = input.nextDouble();
        input.nextLine(); // Membersihkan buffer

        // Membuat objek baru dan menambahkannya ke ArrayList
        DataNilai dataBaru = new DataNilai(nim, nama, n1, n2, uts, n4, n5);
        daftarDataNilai.add(dataBaru);
        System.out.println("Data berhasil disimpan!");
    }

    // Metode untuk "Tampilkan Data" (Membaca dari ArrayList)
    private static void tampilkanData() {
        System.out.println("\n--- Daftar Nilai Mahasiswa ---");
        
        if (daftarDataNilai.isEmpty()) {
            System.out.println("Belum ada data yang disimpan.");
            return;
        }

        // Header tabel
        System.out.println("-------------------------------------------------");
        System.out.printf("| %-4s | %-12s | %-15s | %-10s |\n", "No", "NIM", "Nama", "Nilai Akhir");
        System.out.println("-------------------------------------------------");

        // Perulangan untuk setiap data di ArrayList
        int no = 1;
        for (DataNilai data : daftarDataNilai) {
            double nilaiAkhir = data.hitungNilaiAkhir();
            System.out.printf("| %-4d | %-12s | %-15s | %-10s |\n", 
                    no, 
                    data.getNim(), 
                    data.getNama(), 
                    df.format(nilaiAkhir));
            no++;
        }
        System.out.println("-------------------------------------------------");
    }

    // Metode untuk "Hapus Data" (Menghapus dari ArrayList)
    private static void hapusData() {
        System.out.println("\n--- Hapus Data Nilai ---");
        if (daftarDataNilai.isEmpty()) {
            System.out.println("Data masih kosong.");
            return;
        }

        System.out.print("Masukkan NIM yang ingin dihapus: ");
        String nimHapus = input.nextLine();

        boolean ditemukan = false;
        // Perulangan untuk mencari data berdasarkan NIM
        for (int i = 0; i < daftarDataNilai.size(); i++) {
            if (daftarDataNilai.get(i).getNim().equalsIgnoreCase(nimHapus)) {
                daftarDataNilai.remove(i);
                ditemukan = true;
                System.out.println("Data dengan NIM " + nimHapus + " berhasil dihapus.");
                break; // Keluar dari loop setelah data ditemukan
            }
        }

        if (!ditemukan) {
            System.out.println("Data dengan NIM " + nimHapus + " tidak ditemukan.");
        }
    }
}
