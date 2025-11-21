/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jacobi;

/**
 *
 * @author Awfajri
 */
public class JacobiMethod {

    public static void main(String[] args) {
        // Matriks koefisien A dan vektor konstanta B
        double[][] A = {{10, 2, -1}, {-3, -6, 2}, {1, 1, 5}};
        double[] B = {27, -61, -21};

        // Inisialisasi tebakan awal (x0, y0, z0)
        double[] x = {0, 0, 0};
        double[] x_new = new double[3];

        // Toleransi error dan iterasi maksimum
        double tolerance = 0.0001; // 0.01%
        int maxIterations = 100;
        int k = 0;
        
        //nama dan npm
        System.out.println("| Nama : Auf Fajri Ramadhani |");
        System.out.println("| NPM  : 2410631170059       |\n");
        
        System.out.println("Metode Jacobi:");
        System.out.printf("%-10s%-15s%-15s%-15s%n", "Iterasi", "x", "y", "z");

        while (k < maxIterations) {
            // Hitung nilai x_new
            x_new[0] = (B[0] - A[0][1] * x[1] - A[0][2] * x[2]) / A[0][0];
            x_new[1] = (B[1] - A[1][0] * x[0] - A[1][2] * x[2]) / A[1][1];
            x_new[2] = (B[2] - A[2][0] * x[0] - A[2][1] * x[1]) / A[2][2];

            // Cek konvergensi
            if (Math.abs(x_new[0] - x[0]) < tolerance &&
                Math.abs(x_new[1] - x[1]) < tolerance &&
                Math.abs(x_new[2] - x[2]) < tolerance) {
                System.out.printf("Solusi konvergen pada iterasi %d:%n", k + 1);
                System.out.printf("x = %.6f, y = %.6f, z = %.6f%n", x_new[0], x_new[1], x_new[2]);
                break;
            }

            // Perbarui nilai x untuk iterasi berikutnya
            x[0] = x_new[0];
            x[1] = x_new[1];
            x[2] = x_new[2];

            System.out.printf("%-10d%-15.6f%-15.6f%-15.6f%n", k + 1, x[0], x[1], x[2]);

            k++;
        }

        if (k == maxIterations) {
            System.out.println("Metode tidak konvergen dalam " + maxIterations + " iterasi.");
        }
    }
}
