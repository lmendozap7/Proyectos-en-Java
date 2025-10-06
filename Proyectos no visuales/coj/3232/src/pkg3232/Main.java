package pkg3232;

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
        String[] minutos = new String[500];
        for (int i = 1; i <= 300; i++) {
            minutos[i] = "-";
        }
        int cantEnvios = entrada.nextInt();
        int totalPuntos = 0, cont = 0;
        for (int i = 0; i < cantEnvios; i++) {
            minutos[entrada.nextInt()] = entrada.next();
        }
        for (int i = 1; i <= 300; i++) {
            if (minutos[i].equals("AC")) {
                totalPuntos = 20 * cont + i;
                break;
            }
            if (!minutos[i].equals("-")) {
                cont++;
            }
        }
        System.out.println(totalPuntos);
    }

}
