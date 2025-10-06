package pkg1279;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int MAXP = 1000000;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int min, max, contPrimos, contDiv, arrPrimos[], longitud;
        arrPrimos = criba(MAXP);
        while (true) {
            min = entrada.nextInt();
            max = entrada.nextInt();
            contDiv = 0;
            contPrimos = 0;
            if (min == -1 && max == -1) {
                break;
            }
            longitud = arrPrimos.length;
            for (int i = 0; i < longitud; i++) {
                if (arrPrimos[i] > max) {
                    break;
                }
                if (arrPrimos[i] >= min && arrPrimos[i] <= max) {
                    contPrimos++;
                    if ((arrPrimos[i] - 1) % 4 == 0 || arrPrimos[i] == 2) {
                        contDiv++;
                    }
                }
            }
            System.out.println(min + " " + max + " " + contPrimos + " " + contDiv);
        }
    }

    public static int[] criba(int num) {
        int[] primos = new int[num];
        int[] esPrimo = new int[num];
        int numPrimos = 0;
        for (int i = 2, j; i < num; i++) {
            if (esPrimo[i] == 0) {
                primos[numPrimos++] = i;
                for (j = i + i; j < num; j += i) {
                    esPrimo[j] = 1;
                }
            }
        }
        return primos;
    }
}
