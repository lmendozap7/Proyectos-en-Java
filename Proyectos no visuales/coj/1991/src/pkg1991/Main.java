/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1991;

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
        for (int i = 0; i < casos; i++) {
            int numero = entrada.nextInt();
            String cadena = entrada.next();
            int contadorTTT = 0;
            int contadorTTH = 0;
            int contadorTHT = 0;
            int contadorTHH = 0;
            int contadorHTT = 0;
            int contadorHTH = 0;
            int contadorHHT = 0;
            int contadorHHH = 0;
            for (int j = 0; j < cadena.length() - 2; j++) {
                String porAhora = cadena.substring(j, j + 3);
                switch (porAhora) {
                    case "TTT":
                        contadorTTT++;
                        break;
                    case "TTH":
                        contadorTTH++;
                        break;
                    case "THT":
                        contadorTHT++;
                        break;
                    case "THH":
                        contadorTHH++;
                        break;
                    case "HTT":
                        contadorHTT++;
                        break;
                    case "HTH":
                        contadorHTH++;
                        break;
                    case "HHT":
                        contadorHHT++;
                        break;
                    case "HHH":
                        contadorHHH++;
                        break;
                }
            }
            System.out.println(numero + " " + contadorTTT + " " + contadorTTH + " " + contadorTHT + " " + contadorTHH + " " + contadorHTT + " " + contadorHTH + " " + contadorHHT + " " + contadorHHH);
        }
    }

}
