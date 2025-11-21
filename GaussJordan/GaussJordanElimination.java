/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GaussJordan;

/**
 *
 * @author Auf Fajri Ramadhani
 */
public class GaussJordanElimination {

    public static void main(String[] args) {
        // Matriks augmented dari soal 2:
        // x1 + x2 + x3 = 6
        // 2x1 + 3x2 + 5x3 = 4
        // 4x1 + 5x2 + 6x3 = 10
        double[][] matrix = {
            {1, 1, 1, 6},
            {2, 3, 5, 4},
            {4, 5, 6, 10}
        };

        solve(matrix);
    }

    public static void solve(double[][] matrix) {
        int n = matrix.length;

        // Proses Eliminasi
        for (int i = 0; i < n; i++) {
            // Pivoting
            int maxRow = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(matrix[k][i]) > Math.abs(matrix[maxRow][i])) {
                    maxRow = k;
                }
            }
            double[] temp = matrix[i];
            matrix[i] = matrix[maxRow];
            matrix[maxRow] = temp;
            
            // Normalisasi baris pivot
            double pivot = matrix[i][i];
            if (pivot == 0) {
                System.out.println("Sistem tidak memiliki solusi unik atau tidak terdefinisi.");
                return;
            }
            for (int j = i; j < n + 1; j++) {
                matrix[i][j] /= pivot;
            }
            
            // Eliminasi elemen lain di kolom yang sama
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matrix[k][i];
                    for (int j = i; j < n + 1; j++) {
                        matrix[k][j] -= factor * matrix[i][j];
                    }
                }
            }
        }

        // Cetak solusi
        System.out.println("-- Nama: Auf Fajri Ramadhani --");
        System.out.println("-- NPM: 2410631170059 -- \n");
        System.out.println("Solusi dari sistem persamaan (Metode Gauss-Jordan):");
        System.out.println("x1 = " + matrix[0][n]);
        System.out.println("x2 = " + matrix[1][n]);
        System.out.println("x3 = " + matrix[2][n]);
    }
}
