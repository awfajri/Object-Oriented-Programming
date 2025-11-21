package tugas_praktikum_5;
/**
 *
 * @author Auf Fajri Ramadhani
 */
import java.util.Scanner;

public class NilaiBeraksi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Tampilan Input");
        System.out.print("NPM             : ");
        String npm = scanner.nextLine();
        System.out.print("Nama Mahasiswa  : ");
        String nama = scanner.nextLine();
        System.out.print("Nilai Kehadiran : ");
        double nilaiKehadiran = scanner.nextDouble();
        System.out.print("Nilai Tugas     : ");
        double nilaiTugas = scanner.nextDouble();
        System.out.print("Nilai UTS       : ");
        double nilaiUTS = scanner.nextDouble();
        System.out.print("Nilai UAS       : ");
        double nilaiUAS = scanner.nextDouble();

        Mahasiswa mahasiswa = new Mahasiswa(npm, nama, nilaiKehadiran, nilaiTugas, nilaiUTS, nilaiUAS);
        
        mahasiswa.tampilkanOutput();
        
        scanner.close();
    }
}
