/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bingoo;

/**
 *
 * @author User
 */
public class bingoo {
    private String[] lagu = {
        "There was a farmer who had a dog,",
        "And Bingo was his name-o.",
        "And Bingo was his name-o."
    };

    public bingoo() {
        for (int tepuk = 0; tepuk <= 5; tepuk++) {
            // Tampilkan baris awal
            System.out.println(lagu[0]);
            System.out.println(lagu[1]);
            
            // Tampilkan BINGO 3 kali
            for (int i = 0; i < 3; i++) {
                System.out.println(buatBarisClap(tepuk));
            }
            
            // Tampilkan baris akhir
            System.out.println(lagu[2]);
        }
    }

    private String buatBarisClap(int jumlahClap) {
        StringBuilder hasil = new StringBuilder();
        String[] huruf = {"B", "I", "N", "G", "O"};
        
        // Tambahkan (clap) sesuai jumlah
        for (int i = 0; i < jumlahClap; i++) {
            hasil.append("(clap)-");
        }
        
        // Tambahkan sisa huruf
        for (int i = jumlahClap; i < huruf.length; i++) {
            hasil.append(huruf[i]);
            if (i < huruf.length - 1) {
                hasil.append("-");
            }
        }
        
        return hasil.toString();
    }
}
