/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metnum_pertemuan_9;

import java.util.Arrays;

public class InterpolasiKuadrat {

    public static void main(String[] args) {
        // Data input
        double[] x = {5.0, 6.0, 7.0};
        double[] y = {0.6990, 0.7782, 0.8451};
        double xi = 6.5; // Nilai x yang akan diinterpolasi

        System.out.println("=================================================");
        System.out.println("Interpolasi Kuadrat untuk log(" + xi + ")");
        System.out.println("Data: x = " + Arrays.toString(x) + ", y = " + Arrays.toString(y));
        System.out.println("=================================================");

        // a. Interpolasi Kuadrat Biasa (Lagrange)
        double resultLagrange = lagrangeInterpolation(x, y, xi);
        System.out.printf("a. Interpolasi Kuadrat Biasa (Lagrange): P(%.1f) = %.5f\n", xi, resultLagrange);

        // b. Interpolasi Kuadrat dengan Pendekatan Divided-Difference Newton
        double resultNewton = newtonDividedDifference(x, y, xi);
        System.out.printf("b. Interpolasi Kuadrat Divided-Difference Newton: P(%.1f) = %.5f\n", xi, resultNewton);

        System.out.println("=================================================");
        // Hasil manual Anda: log 6.5 = 0.8131375 dibulatkan menjadi 0.8132
        System.out.println("Hasil Jawaban Manual Anda (dibulatkan): 0.8132");
        System.out.println("=================================================");
    }

    public static double lagrangeInterpolation(double[] x, double[] y, double xi) {
        double x0 = x[0], x1 = x[1], x2 = x[2];
        double y0 = y[0], y1 = y[1], y2 = y[2];

        // Hitung Basis Polinomial Lagrange L0(xi), L1(xi), L2(xi)
        // L0(x) = (x - x1)(x - x2) / ((x0 - x1)(x0 - x2))
        double L0 = (xi - x1) * (xi - x2) / ((x0 - x1) * (x0 - x2));

        // L1(x) = (x - x0)(x - x2) / ((x1 - x0)(x1 - x2))
        double L1 = (xi - x0) * (xi - x2) / ((x1 - x0) * (x1 - x2));

        // L2(x) = (x - x0)(x - x1) / ((x2 - x0)(x2 - x1))
        double L2 = (xi - x0) * (xi - x1) / ((x2 - x0) * (x2 - x1));

        // Hitung Polinomial P(xi)
        double P_xi = y0 * L0 + y1 * L1 + y2 * L2;

        System.out.printf("\n--- Detail Lagrange ---\n");
        System.out.printf("L0(%.1f) = %.4f\n", xi, L0);
        System.out.printf("L1(%.1f) = %.4f\n", xi, L1);
        System.out.printf("L2(%.1f) = %.4f\n", xi, L2);
        System.out.printf("P(%.1f) = (%.4f * %.4f) + (%.4f * %.4f) + (%.4f * %.4f) = %.7f\n",
                           xi, y0, L0, y1, L1, y2, L2, P_xi);
        System.out.printf("Hasil P(%.1f) ≈ %.5f\n", xi, P_xi);
        System.out.println("------------------------\n");

        return P_xi;
    }

    public static double newtonDividedDifference(double[] x, double[] y, double xi) {
        int n = x.length; // n = 3 untuk interpolasi kuadrat (derajat 2)
        
        // Buat tabel Divided-Difference. Matriks f[i][j] akan menyimpan 
        // Divided-Difference ke-j yang menggunakan titik-titik dari xi hingga x(i+j).
        double[][] f = new double[n][n];

        // Orde 0: f[i][0] = y[i]
        for (int i = 0; i < n; i++) {
            f[i][0] = y[i];
        }

        // Orde 1 hingga (n-1)
        for (int j = 1; j < n; j++) {
            for (int i = 0; i < n - j; i++) {
                // f[i][j] = (f[i+1][j-1] - f[i][j-1]) / (x[i+j] - x[i])
                f[i][j] = (f[i + 1][j - 1] - f[i][j - 1]) / (x[i + j] - x[i]);
            }
        }

        // Koefisien Polinomial Newton adalah diagonal atas: f[0][0], f[0][1], f[0][2], ...
        double b0 = f[0][0]; // f[x0]
        double b1 = f[0][1]; // f[x0, x1]
        double b2 = f[0][2]; // f[x0, x1, x2]

        // Hitung Polinomial P(xi)
        // P(x) = b0 + b1*(x - x0) + b2*(x - x0)*(x - x1)
        double term1 = b0; // f[x0]
        double term2 = b1 * (xi - x[0]); // f[x0, x1](x - x0)
        double term3 = b2 * (xi - x[0]) * (xi - x[1]); // f[x0, x1, x2](x - x0)(x - x1)

        double P_xi = term1 + term2 + term3;
        
        System.out.printf("\n--- Detail Divided-Difference Newton ---\n");
        System.out.printf("Koefisien:\n");
        System.out.printf("b0 = f[x0] = %.4f\n", b0);
        System.out.printf("b1 = f[x0, x1] = %.4f\n", b1);
        System.out.printf("b2 = f[x0, x1, x2] = %.6f\n", b2);
        
        System.out.printf("P(%.1f) = %.4f + (%.4f * (%.1f-%.1f)) + (%.6f * (%.1f-%.1f) * (%.1f-%.1f))\n",
                           xi, b0, b1, xi, x[0], b2, xi, x[0], xi, x[1]);
        System.out.printf("P(%.1f) = %.4f + %.7f + %.7f\n", xi, term1, term2, term3);
        System.out.printf("P(%.1f) = %.7f\n", xi, P_xi);
        System.out.printf("Hasil P(%.1f) ≈ %.5f\n", xi, P_xi);
        System.out.println("----------------------------------------\n");


        return P_xi;
    }
}