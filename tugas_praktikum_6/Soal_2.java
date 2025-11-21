/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_6;
import java.util.Scanner;
/**
 *
 * @auf fajri ramadhani
 */
public class Soal_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nama: Auf Fajri Ramadhani");
        System.out.println("NPM: 2410631170059\n");
        System.out.print("Masukkan nilai n (<=10): ");
        int n = input.nextInt();

        if (n > 10) {
            System.out.println("Nilai n harus <= 10");
            return;
        }

        System.out.println("\nTabel Perkalian " + n + " x " + n);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
        input.close();
    }
}
