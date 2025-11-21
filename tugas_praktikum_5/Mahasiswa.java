package tugas_praktikum_5;
/**
 *
 * @author Auf Fajri Ramadhani
 */
import java.text.DecimalFormat;

public class Mahasiswa {
    String npm;
    String nama;
    double nilaiKehadiran;
    double nilaiTugas;
    double nilaiUTS;
    double nilaiUAS;

    public Mahasiswa (String npm, String nama, double nilaiKehadiran, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.npm = npm;
        this.nama = nama;
        this.nilaiKehadiran = nilaiKehadiran;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }

    public double HitungNilaiAkhir() {
        return (0.1 * nilaiKehadiran) + (0.2 * nilaiTugas) + (0.3 * nilaiUTS) + (0.4 * nilaiUAS);
    }

    public double hitungRataRata(){
        return (nilaiKehadiran + nilaiTugas + nilaiUTS + nilaiUAS) / 4;
    }

    public String tentukanGrade(){
        double nilaiAkhir = HitungNilaiAkhir();
        if (nilaiAkhir >= 76) {
            return "A";
        } else if (nilaiAkhir >= 66) {
            return "B";
        } else if (nilaiAkhir >= 56) {
            return "C";
        } else if (nilaiAkhir >= 46) {
            return "D";
        } else {
            return "E";
        }

    }
    public String tentukanKeterangan(){
        double nilaiAkhir = HitungNilaiAkhir();
        if (nilaiAkhir >= 76) {
            return "ISTIMEWA";
        } else if (nilaiAkhir >= 66) {
            return "BAIK";
        } else if (nilaiAkhir >= 56) {
            return "CUKUP";
        } else if (nilaiAkhir >= 46) {
            return "KURANG";
        } else {
            return "KURANG SEKALI";
        }

    }
    public void tampilkanOutput(){
        DecimalFormat df = new DecimalFormat("#.##"); 

        System.out.println("\nTampilan Output");
        System.out.println("NPM Mahasiswa  : " + this.npm);
        System.out.println("Nama Mahasiswa : " + this.nama);
        System.out.println("Nilai Rata-rata: " + df.format(hitungRataRata()));
        System.out.println("Grade          : " + tentukanGrade());
        System.out.println("Keterangan     : " + tentukanKeterangan());

    }
    

}
