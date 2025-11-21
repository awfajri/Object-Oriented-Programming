/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tugas_Praktikum_3;

/**
 *
 * @author auf fajri
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 konversi = new KonversiSuhu2();
        double celciusValue = 25.0;
        double fahrenheitValue = 77.0;

        System.out.println("== Auf Fajri Ramadhani ==");
        System.out.println("== 2410631170059 ==");
        System.out.println("-------------------------");
        System.out.println("=== Konversi Suhu ===");
        System.out.println(celciusValue + " derajat Celcius = " + konversi.celciusToFahrenheit(celciusValue) + " derajat Fahrenheit");
        System.out.println(celciusValue + " derajat Celcius = " + konversi.celciusToReamur(celciusValue) + " derajat Reamur");
        System.out.println(fahrenheitValue + " derajat Fahrenheit = " + konversi.fahrenheitToReamur(fahrenheitValue) + " derajat Reamur");
    }
}