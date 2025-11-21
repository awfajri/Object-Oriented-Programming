/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_6;

/**
 *
 * @auf fajri ramadhani
 */
public class Soal_1 {
    public static void main(String[] args) {
        System.out.println("Nama: Auf Fajri Ramadhani");
        System.out.println("NPM: 2410631170059\n");
        
        System.out.println("Menggunakan for loop:");
        for (char c = 'Z'; c >= 'A'; c--) {
            System.out.print(c + " ");
        }

        System.out.println("\n\nMenggunakan while loop:");
        char w = 'Z';
        while (w >= 'A') {
            System.out.print(w + " ");
            w--;
        }

        System.out.println("\n\nMenggunakan do-while loop:");
        char d = 'Z';
        do {
            System.out.print(d + " ");
            d--;
        } while (d >= 'A');
    }

    
}
