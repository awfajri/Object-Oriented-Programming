/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GaussSeidel;

/**
 *
 * @author Awfajri
 */
public class GaussSeidelMethod {

    public static void main(String[] args) {
        // Matriks koefisien A dan vektor konstanta B
        double[][] A = {{10, 2, -1}, {-3, -6, 2}, {1, 1, 5}};
        double[] B = {27, -61, -21};
        
        //nama dan npm
        System.out.println("| Nama : Auf Fajri Ramadhani |");
        System.out.println("| NPM  : 2410631170059       |\n");

        // Inisialisasi tebakan awal
        double[] x = {0, 0, 0};
        double[] x_old = new double[3];

        // Toleransi error dan iterasi maksimum
        double tolerance = 0.0001; // 0.01%
        int maxIterations = 100;
        int k = 0;

        System.out.println("Metode Gauss-Seidel:");
        System.out.printf("%-10s%-15s%-15s%-15s%n", "Iterasi", "x", "y", "z");

        while (k < maxIterations) {
            // Salin nilai x saat ini untuk perhitungan error
            x_old[0] = x[0];
            x_old[1] = x[1];
            x_old[2] = x[2];

            // Hitung nilai x, y, dan z dengan menggunakan nilai yang paling baru
            x[0] = (B[0] - A[0][1] * x[1] - A[0][2] * x[2]) / A[0][0];
            x[1] = (B[1] - A[1][0] * x[0] - A[1][2] * x[2]) / A[1][1];
            x[2] = (B[2] - A[2][0] * x[0] - A[2][1] * x[1]) / A[2][2];

            // Cek konvergensi
            if (Math.abs(x[0] - x_old[0]) < tolerance &&
                Math.abs(x[1] - x_old[1]) < tolerance &&
                Math.abs(x[2] - x_old[2]) < tolerance) {
                System.out.printf("Solusi konvergen pada iterasi %d:%n", k + 1);
                System.out.printf("x = %.6f, y = %.6f, z = %.6f%n", x[0], x[1], x[2]);
                break;
            }

            System.out.printf("%-10d%-15.6f%-15.6f%-15.6f%n", k + 1, x[0], x[1], x[2]);

            k++;
        }

        if (k == maxIterations) {
            System.out.println("Metode tidak konvergen dalam " + maxIterations + " iterasi.");
        }
    }
}