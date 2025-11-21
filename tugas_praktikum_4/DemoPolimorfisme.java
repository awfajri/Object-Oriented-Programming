/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas_praktikum_4;

/**
 *
 * @author Auf Fajari Ramadhani
 */
public class DemoPolimorfisme {
    public static void main(String[] args) {
        // Mendeklarasikan objek menggunakan tipe data kelas dasar (polimorfisme)
        BangunRuang kubus = new Kubus(5);
        BangunRuang balok = new Balok(10, 4, 5);
        
        //nama dan npm
        System.out.println("| Nama : Auf Fajri Ramadhani |");
        System.out.println("| NPM  : 2410631170059       |\n");

        System.out.println("--- Perhitungan Kubus ---");
        System.out.println("Volume Kubus: " + kubus.hitungVolume());
        System.out.println("Luas Permukaan Kubus: " + kubus.hitungLuasPermukaan());

        System.out.println("\n--- Perhitungan Balok ---");
        System.out.println("Volume Balok: " + balok.hitungVolume());
        System.out.println("Luas Permukaan Balok: " + balok.hitungLuasPermukaan());
    }
}
