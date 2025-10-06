package pkg2637;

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
        int casos = entrada.nextInt(), cantNum, preguntas, num, min, max, numerosOriginales[];
        BigInteger suma = BigInteger.ZERO, sumatoria[];
        for (int i = 0; i < casos; i++) {
            cantNum = entrada.nextInt();
            preguntas = entrada.nextInt();
            numerosOriginales = new int[cantNum];
            sumatoria = new BigInteger[cantNum];
            for (int j = 0; j < cantNum; j++) {
                num = entrada.nextInt();
                numerosOriginales[j] = num;
                suma = suma.add(BigInteger.valueOf(num));
                sumatoria[j] = suma;
            }
            suma = BigInteger.ZERO;
            for (int j = 0; j < preguntas; j++) {
                min = entrada.nextInt();
                max = entrada.nextInt();
                System.out.println(sumatoria[max].subtract(sumatoria[min]).add(BigInteger.valueOf(numerosOriginales[min])));
            }
            if (i != casos - 1) {
                System.out.println();
            }
        }
    }
}
