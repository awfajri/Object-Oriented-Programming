/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metnum_pertemuan_9;

/**
 *
 * @author User
 */
public class RegresiLinear {
    public static void main(String[] args) {
        // Data
        double[] x = {1, 2};
        double[] y = {4, 9};
        
        // Hitung jumlah
        double sumX = 3;
        double sumY = 13;
        double sumXY = 22;
        double sumX2 = 5;
        int n = 2;
        
        // Hitung b
        double b = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        
        // Hitung a
        double a = (sumY / n) - b * (sumX / n);
        
        // Output
        System.out.println("REGRESI LINEAR");
        System.out.println("Data:");
        System.out.println("x: 1, 2");
        System.out.println("y: 4, 9");
        System.out.println("Persamaan: y = " + a + " + " + b + "x");
    }
}
