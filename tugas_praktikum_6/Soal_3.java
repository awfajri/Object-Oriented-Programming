/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_6;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Soal_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nama: Auf Fajri Ramadhani");
        System.out.println("NPM: 2410631170059\n");
        
        System.out.print("Masukkan jumlah bilangan Fibonacci: ");
        int n = input.nextInt();

        int a = 0, b = 1;
        System.out.print("Deret Fibonacci: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        input.close();
    }

    
}
