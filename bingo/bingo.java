/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bingo;

/**
 *
 * @Auf Fajri Ramadhani
 */
public class bingo {
    private String[] lyrics = {
        "There was a farmer who had a dog,",
        "And Bingo was his name-o.",
        "B-I-N-G-O",
        "B-I-N-G-O",
        "B-I-N-G-O",
        "And Bingo was his name-o."
    };

    public bingo() {
        System.out.println("\n=== BINGO SONG ===\n");
        for (int clap = 0; clap <= 5; clap++) {
            System.out.println("Verse " + (clap + 1) + ":");
            System.out.println("------------");
            for (int i = 0; i < 1; i++) {
                System.out.println(lyrics[0]);
                System.out.println(lyrics[1]);
                for (int j = 0; j < 3; j++) {
                    System.out.println(getBingoLine(clap));
                }
                System.out.println(lyrics[5]);
            }
            System.out.println();
        }
    }

    private String getBingoLine(int clap) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < clap; i++) sb.append("(clap)-");
        String[] letters = {"B", "I", "N", "G", "O"};
        for (int i = clap; i < letters.length; i++) {
            sb.append(letters[i]);
            if (i < letters.length - 1) sb.append("-");
        }
        return sb.toString();
    }
}
