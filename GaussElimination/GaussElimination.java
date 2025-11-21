/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GaussElimination;

/**
 *
 * @author auf fajri ramadhani
 */
public class GaussElimination {
    public static void main(String[] args) {
        // Matriks augmented dari soal 1:
        // x + y + z = 6
        // 2x - y + z = 3
        // 3x + y - z = 2
        double[][] matrix = {
            {1, 1, 1, 6},
            {2, -1, 1, 3},
            {3, 1, -1, 2}
        };

        solve(matrix);
    }

    public static void solve(double[][] matrix) {
        int n = matrix.length;

        // Proses Eliminasi Maju (Forward Elimination)
        for (int i = 0; i < n; i++) {
            // Pivoting (opsional, tapi disarankan)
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
            for (int j = i; j < n + 1; j++) {
                matrix[i][j] /= pivot;
            }

            // Eliminasi
            for (int k = i + 1; k < n; k++) {
                double factor = matrix[k][i];
                for (int j = i; j < n + 1; j++) {
                    matrix[k][j] -= factor * matrix[i][j];
                }
            }
        }
        
        // Substitusi Balik (Backward Substitution)
        double[] solutions = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double sum = 0.0;
            for (int j = i + 1; j < n; j++) {
                sum += matrix[i][j] * solutions[j];
            }
            solutions[i] = matrix[i][n] - sum;
        }

        // Cetak solusi
        System.out.println("-- Nama: Auf Fajri Ramadhani --");
        System.out.println("-- NPM: 2410631170059 -- \n");
        System.out.println("Solusi dari sistem persamaan (Metode Gauss):");
        System.out.println("x = " + solutions[0]);
        System.out.printf("y = %.2f\n", solutions[1]);
        System.out.println("z = " + solutions[2]);
    }
}
