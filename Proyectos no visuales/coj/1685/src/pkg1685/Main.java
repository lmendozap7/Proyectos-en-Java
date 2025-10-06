package pkg1685;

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
        int contador = 0, cantNum = entrada.nextInt(), numeros[] = new int[cantNum];
        for (int i = 0; i < cantNum; i++) {
            numeros[i] = entrada.nextInt();
        }
        int numero = entrada.nextInt();
        Arrays.sort(numeros);
        for (int i = 0; i < cantNum; i++) {
            if (Arrays.binarySearch(numeros, numero - numeros[i]) >= 0) {
                contador++;
            }
        }
        System.out.println(contador / 2);
    }

}
