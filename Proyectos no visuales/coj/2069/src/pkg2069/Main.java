package pkg2069;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt(), tiempoContexto, problemas, suma, indice, total, tiempos[];
        for (int i = 0; i < casos; i++) {
            suma = 5;
            total = 0;
            indice = 0;
            tiempoContexto = entrada.nextInt();
            problemas = entrada.nextInt();
            tiempos = new int[problemas];
            for (int j = 0; j < problemas; j++) {
                tiempos[j] = entrada.nextInt();
            }
            Arrays.sort(tiempos);
            for (int j = 0; j < problemas; j++) {
                suma += tiempos[j];
                if (suma <= tiempoContexto) {
                    indice++;
                    total += suma;
                } else {
                    break;
                }
            }
            System.out.println(indice + " " + total);
        }
    }
}
