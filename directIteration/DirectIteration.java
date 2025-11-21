package directIteration;
/**
 *
 * @ Auf Fajri Ramadhani
 */
import java.lang.Math;

public class DirectIteration {

    public static void main(String[] args) {
        // Inisialisasi tebakan awal
        double x = 1.0;
        double y = 1.0;

        // Iterasi dan perhitungan
        for (int i = 1; i <= 3; i++) {
            System.out.println("Iterasi ke-" + i + ":");

            // Simpan nilai lama untuk perhitungan error
            double x_old = x;
            double y_old = y;

            // Hitung nilai x dan y yang baru
            x = Math.sqrt(1 + y_old);
            y = Math.sqrt(5 - x_old);

            // Hitung error relatif (%)
            double error_x = Math.abs((x - x_old) / x) * 100;
            double error_y = Math.abs((y - y_old) / y) * 100;

            // Cetak hasil
            System.out.printf("x_%d = %.4f%n", i, x);
            System.out.printf("y_%d = %.4f%n", i, y);
            System.out.printf("Error x = %.4f%%%n", error_x);
            System.out.printf("Error y = %.4f%%%n", error_y);
            System.out.println();
        }
    }
}
