/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_10_hitungHari;

/**
 *
 * @author User
 */
public class HitungHari {
    public int hitung(int tahun, String bulan) {
        int jumlahHari;

        switch (bulan) {
            case "Februari":
                // Cek tahun kabisat
                // Tahun kabisat adalah tahun yang habis dibagi 4,
                // kecuali jika habis dibagi 100 tapi tidak habis dibagi 400.
                if ((tahun % 4 == 0 && tahun % 100 != 0) || (tahun % 400 == 0)) {
                    jumlahHari = 29;
                } else {
                    jumlahHari = 28;
                }
                break;
            // Bulan-bulan dengan 30 hari
            case "April":
            case "Juni":
            case "September":
            case "November":
                jumlahHari = 30;
                break;
            // Bulan-bulan dengan 31 hari
            case "Januari":
            case "Maret":
            case "Mei":
            case "Juli":
            case "Agustus":
            case "Oktober":
            case "Desember":
                jumlahHari = 31;
                break;
            // Default jika terjadi kesalahan
            default:
                jumlahHari = 0; // atau bisa juga -1 untuk menandakan error
                break;
        }
        return jumlahHari;
    }
    
}
