/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2459;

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
        while (entrada.hasNextLine()) {
            String palabras[] = entrada.nextLine().split(" ");
            List<String> jugadorA = new ArrayList<>();
            for (String palabra : palabras) {
                if (!palabra.equals("")) {
                    jugadorA.add(palabra);
                }
            }
            palabras = entrada.nextLine().split(" ");
            List<String> jugadorB = new ArrayList<>();
            for (String palabra : palabras) {
                if (!palabra.equals("")) {
                    jugadorB.add(palabra);
                }
            }
            palabras = entrada.nextLine().split(" ");
            List<String> jugadorC = new ArrayList<>();
            for (String palabra : palabras) {
                if (!palabra.equals("")) {
                    jugadorC.add(palabra);
                }
            }
            int suma1 = 0, suma2 = 0, suma3 = 0;

            for (String jugadorA1 : jugadorA) {
                if (!jugadorB.contains(jugadorA1) && !jugadorC.contains(jugadorA1)) {
                    suma1 += 3;
                }
                if ((!jugadorB.contains(jugadorA1) && jugadorC.contains(jugadorA1))) {
                    suma1 += 2;
                }
                if (jugadorB.contains(jugadorA1) && !jugadorC.contains(jugadorA1)) {
                    suma1 += 2;
                }
                if (jugadorB.contains(jugadorA1) && jugadorC.contains(jugadorA1)) {
                    suma1 += 1;
                }
            }
            for (String jugadorB1 : jugadorB) {
                if (!jugadorA.contains(jugadorB1) && !jugadorC.contains(jugadorB1)) {
                    suma2 += 3;
                }
                if ((!jugadorA.contains(jugadorB1) && jugadorC.contains(jugadorB1))) {
                    suma2 += 2;
                }
                if (jugadorA.contains(jugadorB1) && !jugadorC.contains(jugadorB1)) {
                    suma2 += 2;
                }
                if (jugadorA.contains(jugadorB1) && jugadorC.contains(jugadorB1)) {
                    suma2 += 1;
                }
            }
            for (String jugadorC1 : jugadorC) {
                if (!jugadorB.contains(jugadorC1) && !jugadorA.contains(jugadorC1)) {
                    suma3 += 3;
                }
                if ((!jugadorB.contains(jugadorC1) && jugadorA.contains(jugadorC1))) {
                    suma3 += 2;
                }
                if (jugadorB.contains(jugadorC1) && !jugadorA.contains(jugadorC1)) {
                    suma3 += 2;
                }
                if (jugadorB.contains(jugadorC1) && jugadorA.contains(jugadorC1)) {
                    suma3 += 1;
                }
            }
            if (entrada.hasNextLine()) {
                entrada.nextLine();
            }
            System.out.println(suma1 + "/" + suma2 + "/" + suma3);

        }
    }

}
