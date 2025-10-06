/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2804;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    static String rellenar(String cadena, int cantidad) {
        StringBuilder relleno = new StringBuilder(cadena);
        while (relleno.length() < cantidad) {
            relleno.insert(0, "0");
        }
        return relleno.toString();
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        String direccionA[];
        String direccionB[];
        String direccionC[];
        long numero1, numero2, numero3;
        for (int i = 0; i < casos; i++) {
            direccionA = entrada.next().split("\\.");
            direccionB = entrada.next().split("\\.");
            direccionC = entrada.next().split("\\.");
            numero1 = Long.valueOf(direccionA[0].concat(rellenar(direccionA[1], 3)).concat(rellenar(direccionA[2], 3)).concat(rellenar(direccionA[3], 3)));
            numero2 = Long.valueOf(direccionB[0].concat(rellenar(direccionB[1], 3)).concat(rellenar(direccionB[2], 3)).concat(rellenar(direccionB[3], 3)));
            numero3 = Long.valueOf(direccionC[0].concat(rellenar(direccionC[1], 3)).concat(rellenar(direccionC[2], 3)).concat(rellenar(direccionC[3], 3)));
            if (numero3 < numero1 || numero3 > numero2) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }
}
