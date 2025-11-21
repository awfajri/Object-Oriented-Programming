/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metnum_pertemuan_9;

/**
 *
 * @author User
 */

import java.util.Scanner;

public class InterpolasiLinear {
    
    // Metode untuk interpolasi linear
    public static double interpolasiLinear(double x1, double y1, double x2, double y2, double x) {
        // Rumus: y = y1 + ((y2 - y1) / (x2 - x1)) * (x - x1)
        return y1 + ((y2 - y1) / (x2 - x1)) * (x - x1);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Data dari soal
        double[] waktu = {1, 2, 3, 4};
        double[] tinggi = {80, 60, 45, 30};
        double tDicari = 2.5;
        
        System.out.println("=== INTERPOLASI LINEAR ===");
        System.out.println("Data Tinggi Benda:");
        System.out.println("Waktu (detik)\tTinggi (meter)");
        for (int i = 0; i < waktu.length; i++) {
            System.out.println(waktu[i] + "\t\t" + tinggi[i]);
        }
        
        System.out.println("\nMencari tinggi pada t = " + tDicari + " detik");
        
        // Mencari interval yang tepat (t = 2.5 berada antara t=2 dan t=3)
        int index = -1;
        for (int i = 0; i < waktu.length - 1; i++) {
            if (tDicari >= waktu[i] && tDicari <= waktu[i + 1]) {
                index = i;
                break;
            }
        }
        
        if (index != -1) {
            double x1 = waktu[index];      // t = 2
            double y1 = tinggi[index];     // tinggi = 60
            double x2 = waktu[index + 1];  // t = 3
            double y2 = tinggi[index + 1]; // tinggi = 45
            
            System.out.println("\nMenggunakan titik:");
            System.out.println("(x1, y1) = (" + x1 + ", " + y1 + ")");
            System.out.println("(x2, y2) = (" + x2 + ", " + y2 + ")");
            
            // Menghitung interpolasi
            double hasil = interpolasiLinear(x1, y1, x2, y2, tDicari);
            
            System.out.println("\nPerhitungan:");
            System.out.println("y = y1 + [(y2 - y1)/(x2 - x1)] x (x - x1)");
            System.out.println("y = " + y1 + " + [(" + y2 + " - " + y1 + ")/(" + x2 + " - " + x1 + ")] x (" + tDicari + " - " + x1 + ")");
            System.out.println("y = " + y1 + " + [" + (y2 - y1) + "/" + (x2 - x1) + "] x " + (tDicari - x1));
            System.out.println("y = " + y1 + " + [" + ((y2 - y1)/(x2 - x1)) + "] x " + (tDicari - x1));
            System.out.println("y = " + y1 + " + " + (((y2 - y1)/(x2 - x1)) * (tDicari - x1)));
            System.out.println("y = " + hasil);
            
            System.out.println("\n=== HASIL ===");
            System.out.println("Tinggi benda pada t = " + tDicari + " detik adalah: " + String.format("%.2f", hasil) + " meter");
            
        } else {
            System.out.println("Tidak dapat melakukan interpolasi untuk t = " + tDicari);
        }
        
        scanner.close();
    }
}