/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trapesium_1_pias;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class MetodeTrapesium {
    
    // Fungsi f(x) = x² + 5x + 3
    public static double fungsi(double x) {
        return Math.pow(x, 2) + 5 * x + 3;
    }
    
    // Metode Trapesium 1 pias
    public static double trapesiumSatuPias(double a, double b) {
        double fa = fungsi(a);
        double fb = fungsi(b);
        return (b - a) * (fa + fb) / 2;
    }
    
    // Integral eksak
    public static double integralEksak(double a, double b) {
        // Anti turunan: (x³/3) + (5x²/2) + 3x
        double Fb = (Math.pow(b, 3) / 3) + (5 * Math.pow(b, 2) / 2) + 3 * b;
        double Fa = (Math.pow(a, 3) / 3) + (5 * Math.pow(a, 2) / 2) + 3 * a;
        return Fb - Fa;
    }
    
    // Hitung galat relatif
    public static double hitungGalat(double aproksimasi, double eksak) {
        return Math.abs((aproksimasi - eksak) / eksak) * 100;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("================================================");
        System.out.println("        PROGRAM METODE TRAPESIUM 1 PIAS");
        System.out.println("        Fungsi: f(x) = x^2 + 5x + 3");
        System.out.println("================================================");
        
        // Input batas bawah dan atas
        System.out.print("Masukkan batas bawah (a): ");
        double a = scanner.nextDouble();
        
        System.out.print("Masukkan batas atas (b): ");
        double b = scanner.nextDouble();
        
        // Validasi input
        if (a >= b) {
            System.out.println("Error: Batas atas harus lebih besar dari batas bawah!");
            scanner.close();
            return;
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("HASIL PERHITUNGAN");
        System.out.println("=".repeat(50));
        
        // Hitung nilai fungsi di titik a dan b
        double fa = fungsi(a);
        double fb = fungsi(b);
        
        System.out.printf("f(%.2f) = (%.2f)^2 + 5*(%.2f) + 3 = %.2f%n", a, a, a, fa);
        System.out.printf("f(%.2f) = (%.2f)^2 + 5*(%.2f) + 3 = %.2f%n", b, b, b, fb);
        
        // Hitung dengan metode trapesium 1 pias
        double luasTrapesium = trapesiumSatuPias(a, b);
        System.out.printf("%nMETODE TRAPESIUM 1 PIAS:%n");
        System.out.printf("Rumus  : (b - a) x [f(a) + f(b)] / 2%n");
        System.out.printf("Perhitungan: (%.2f - %.2f) x (%.2f + %.2f) / 2%n", b, a, fa, fb);
        System.out.printf("         = %.2f x %.2f%n", (b - a), (fa + fb)/2);
        System.out.printf("Hasil  : %.3f satuan luas%n", luasTrapesium);
        
        // Hitung integral eksak
        double luasEksak = integralEksak(a, b);
        System.out.printf("%nINTEGRAL EKSAK:%n");
        System.out.printf("Rumus  : [x^3/3 + 5x^2/2 + 3x] dari %.2f sampai %.2f%n", a, b);
        System.out.printf("Hasil  : %.3f satuan luas%n", luasEksak);
        
        // Hitung galat
        double galat = hitungGalat(luasTrapesium, luasEksak);
        System.out.printf("%nANALISIS GALAT:%n");
        System.out.printf("Galat Relatif = |(Aproksimasi - Eksak)| / Eksak x 100%%%n");
        System.out.printf("               = |(%.3f - %.3f)| / %.3f x 100%%%n", luasTrapesium, luasEksak, luasEksak);
        System.out.printf("               = %.3f%%%n", galat);
        
        // Interpretasi hasil
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INTERPRETASI HASIL:");
        System.out.println("=".repeat(50));
        
        if (galat < 5) {
            System.out.println("METODE TRAPESIUM 1 PIAS MEMBERIKAN HASIL YANG AKURAT");
        } else if (galat < 15) {
            System.out.println("Metode trapesium 1 pias cukup baik, tapi ada ruang untuk perbaikan");
        } else {
            System.out.println("Metode trapesium 1 pias kurang akurat untuk interval ini");
            System.out.println("Disarankan menggunakan metode trapesium multi-pias");
        }
        
        System.out.printf("%nPerbandingan:%n");
        System.out.printf("Trapesium 1 pias : %.3f satuan luas%n", luasTrapesium);
        System.out.printf("Nilai eksak       : %.3f satuan luas%n", luasEksak);
        System.out.printf("Selisih           : %.3f satuan luas%n", Math.abs(luasTrapesium - luasEksak));
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PROGRAM SELESAI");
        System.out.println("=".repeat(50));
        
        scanner.close();
    }
}