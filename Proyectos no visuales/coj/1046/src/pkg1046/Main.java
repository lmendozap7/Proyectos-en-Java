package pkg1046;

import java.math.BigInteger;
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
        int casos = entrada.nextInt(), min, max, suma[];
        BigInteger acumulado = BigInteger.ZERO;
        for (int i = 0; i < casos; i++) {
            min = entrada.nextInt();
            max = entrada.nextInt();
            suma = new int[max - min + 1];
            for (int j = min, k = 0; j <= max; j++, k++) {
                suma[k] = j * (j + 1) * (j + 2);
                acumulado = acumulado.add(BigInteger.valueOf(suma[k]));
            }
            System.out.println(acumulado.mod(BigInteger.valueOf(100)));
            acumulado = BigInteger.ZERO;
        }
    }
}
