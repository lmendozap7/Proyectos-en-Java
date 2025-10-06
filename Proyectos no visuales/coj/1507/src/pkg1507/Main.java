/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1507;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        int cantCartas;
        String baraja;
        List<String> spade = new ArrayList<>();
        List<String> heart = new ArrayList<>();
        List<String> club = new ArrayList<>();
        List<String> diamond = new ArrayList<>();
        String carta;
        for (int i = 0; i < casos; i++) {
            cantCartas = entrada.nextInt();
            for (int j = 0; j < cantCartas; j++) {
                carta = entrada.next();
                if (carta.contains("S")) {
                    spade.add(carta);
                } else if (carta.contains("H")) {
                    heart.add(carta);
                } else if (carta.contains("C")) {
                    club.add(carta);
                } else if (carta.contains("D")) {
                    diamond.add(carta);
                }
            }
            if (spade.contains("AS")) {
                System.out.print("AS ");
            }
            if (heart.contains("AH")) {
                System.out.print("AH ");
            }
            if (club.contains("AC")) {
                System.out.print("AC ");
            }
            if (diamond.contains("AD")) {
                System.out.print("AD ");
            }
            for (int j = 2; j < 10; j++) {
                baraja = String.valueOf(j).concat("S");
                if (spade.contains(baraja)) {
                    System.out.print(baraja.concat(" "));
                }
                baraja = String.valueOf(j).concat("H");
                if (heart.contains(baraja)) {
                    System.out.print(baraja.concat(" "));
                }
                baraja = String.valueOf(j).concat("C");
                if (club.contains(baraja)) {
                    System.out.print(baraja.concat(" "));
                }
                baraja = String.valueOf(j).concat("D");
                if (diamond.contains(baraja)) {
                    System.out.print(baraja.concat(" "));
                }
            }
            if (spade.contains("TS")) {
                System.out.print("TS ");
            }
            if (heart.contains("TH")) {
                System.out.print("TH ");
            }
            if (club.contains("TC")) {
                System.out.print("TC ");
            }
            if (diamond.contains("TD")) {
                System.out.print("TD ");
            }
            if (spade.contains("JS")) {
                System.out.print("JS ");
            }
            if (heart.contains("JH")) {
                System.out.print("JH ");
            }
            if (club.contains("JC")) {
                System.out.print("JC ");
            }
            if (diamond.contains("JD")) {
                System.out.print("JD ");
            }
            if (spade.contains("QS")) {
                System.out.print("QS ");
            }
            if (heart.contains("QH")) {
                System.out.print("QH ");
            }
            if (club.contains("QC")) {
                System.out.print("QC ");
            }
            if (diamond.contains("QD")) {
                System.out.print("QD ");
            }
            if (spade.contains("KS")) {
                System.out.print("KS ");
            }
            if (heart.contains("KH")) {
                System.out.print("KH ");
            }
            if (club.contains("KC")) {
                System.out.print("KC ");
            }
            if (diamond.contains("KD")) {
                System.out.print("KD ");
            }
            spade.clear();
            heart.clear();
            club.clear();
            diamond.clear();
            System.out.println();
        }
    }

}
