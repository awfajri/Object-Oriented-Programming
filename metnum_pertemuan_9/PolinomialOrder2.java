/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metnum_pertemuan_9;

/**
 *
 * @author User
 */
public class PolinomialOrder2 {
    
    public static void main(String[] args) {
        // Data dari soal
        double[] x = {1, 2, 3, 4};
        double[] y = {2, 5, 10, 17};
        
        System.out.println("INTERPOLASI POLINOMIAL ORDER 2");
        System.out.println("Data:");
        System.out.println("x: 1, 2, 3, 4");
        System.out.println("y: 2, 5, 10, 17");
        System.out.println("Mencari persamaan: y = ax^2 + bx + c");
        
        // Menggunakan 3 titik pertama
        double x1 = 1, y1 = 2;
        double x2 = 2, y2 = 5; 
        double x3 = 3, y3 = 10;
        
        System.out.println("Menggunakan titik:");
        System.out.println("(1,2), (2,5), (3,10)");
        
        // Sistem persamaan
        System.out.println("Sistem persamaan:");
        System.out.println("a + b + c = 2");
        System.out.println("4a + 2b + c = 5");
        System.out.println("9a + 3b + c = 10");
        
        // Eliminasi
        double eq1 = 3; // 3a + b = 3
        double eq2 = 5; // 5a + b = 5
        
        System.out.println("Eliminasi:");
        System.out.println("3a + b = 3");
        System.out.println("5a + b = 5");
        
        // Menghitung a, b, c
        double a = (eq2 - eq1) / 2;
        double b = eq1 - (3 * a);
        double c = 2 - a - b;
        
        System.out.println("(5a + b) - (3a + b) = 5 - 3");
        System.out.println("2a = 2");
        System.out.println("a = 1");
        
        System.out.println("Substitusi a=1 ke 3a + b = 3:");
        System.out.println("3(1) + b = 3");
        System.out.println("b = 0");
        
        System.out.println("Substitusi a=1, b=0 ke a + b + c = 2:");
        System.out.println("1 + 0 + c = 2");
        System.out.println("c = 1");
        
        System.out.println("HASIL:");
        System.out.println("y = x^2 + 1");
        
        // Verifikasi
        System.out.println("Verifikasi:");
        for (int i = 0; i < x.length; i++) {
            double y_hitung = a * x[i] * x[i] + b * x[i] + c;
            System.out.println("x = " + x[i] + " -> y = " + (int)y_hitung);
        }
    }
}