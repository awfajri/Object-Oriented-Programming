/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_Praktikum_3;

/**
 *
 * @author auf fajri
 */
public class MatematikaInheritence {
    public static void main(String[] args) {
        Matematika2 m2 = new Matematika2();
        int a = 21;
        int b = 10;
        
        System.out.println("== Auf Fajri Ramadhani ==");
        System.out.println("== 2410631170059 ==");
        System.out.println("-------------------------");
        System.out.println("== Operasi Matematika Inheritance ==");
        System.out.println("| Pertambahan: " + a + " + " + b + " = " + m2.pertambahan(a, b)+ " |");
        System.out.println("| Pengurangan: " + a + " - " + b + " = " + m2.pengurangan(a, b)+ " |");
        System.out.println("| Perkalian: " + a + " * " + b + " = " + m2.perkalian(a, b)+ " |");
        System.out.println("| Pembagian: " + a + " / " + b + " = " + m2.pembagian(a, b)+ " |");
        System.out.println("| Modulus: " + a + " % " + b + " = " + m2.modulus(a, b)+ " |");
        System.out.println("-------------------------");
    }
}
