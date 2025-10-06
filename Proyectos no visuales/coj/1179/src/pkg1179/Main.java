package pkg1179;

import java.util.Arrays;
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
        int casos = entrada.nextInt(), tiendas, distancia, posiciones[];
        for (int i = 0; i < casos; i++) {
            tiendas = entrada.nextInt();
            posiciones = new int[tiendas];
            distancia = 0;
            for (int j = 0; j < tiendas; j++) {
                posiciones[j] = entrada.nextInt();
            }
            Arrays.sort(posiciones);
            for (int j = 1; j < tiendas; j++) {
                distancia += posiciones[j] - posiciones[j - 1];
            }
            System.out.println(distancia + (posiciones[tiendas - 1] - posiciones[0]));
        }
    }
}
