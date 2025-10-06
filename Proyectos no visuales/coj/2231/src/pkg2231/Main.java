/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2231;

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
        int rondas = entrada.nextInt();
        int a = 0, b = 0;
        String palabraA, palabraB;
        for (int i = 0; i < rondas; i++) {
            palabraA = entrada.next();
            palabraB = entrada.next();
            if (!palabraA.equals(palabraB)) {
                if ((palabraA.equals("rock") && palabraB.equals("scissors")) || (palabraA.equals("scissors") && palabraB.equals("paper")) || (palabraA.equals("paper") && palabraB.equals("rock"))) {
                    a++;
                } else {
                    b++;
                }
            }
        }
        if (a == b) {
            System.out.println("tied");
        } else if (a > b) {
            System.out.println("A win");
        } else {
            System.out.println("B win");
        }
    }

}
