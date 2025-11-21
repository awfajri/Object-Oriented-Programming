package tugas_praktikum_8;

/**
 * @author Auf Fajri Ramadhani
 */
public class DataNilai {
    // Enkapsulasi: Atribut dibuat private
    private String nim;
    private String nama;
    private double nilai1; // 10%
    private double nilai2; // 15%
    private double nilaiUTS; // 25%
    private double nilai4; // 15%
    private double nilai5; // 35%

    // Konstruktor untuk inisialisasi objek
    public DataNilai(String nim, String nama, double n1, double n2, double uts, double n4, double n5) {
        this.nim = nim;
        this.nama = nama;
        this.nilai1 = n1;
        this.nilai2 = n2;
        this.nilaiUTS = uts;
        this.nilai4 = n4;
        this.nilai5 = n5;
    }

    // Metode untuk menghitung Nilai Akhir berdasarkan bobot
    public double hitungNilaiAkhir() {
        return (nilai1 * 0.10) +
               (nilai2 * 0.15) +
               (nilaiUTS * 0.25) +
               (nilai4 * 0.15) +
               (nilai5 * 0.35);
    }

    // Getter untuk mengambil NIM (dibutuhkan untuk pencarian/penghapusan)
    public String getNim() {
        return nim;
    }

    // Getter untuk mengambil Nama (dibutuhkan untuk tampilan)
    public String getNama() {
        return nama;
    }
}
